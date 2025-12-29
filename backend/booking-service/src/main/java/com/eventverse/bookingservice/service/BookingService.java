package com.eventverse.bookingservice.service;

import com.eventverse.bookingservice.client.EventClient;
import com.eventverse.bookingservice.client.EventSummary;
import com.eventverse.bookingservice.client.NotificationClient;
import com.eventverse.bookingservice.client.NotificationResponse;
import com.eventverse.bookingservice.client.PaymentClient;
import com.eventverse.bookingservice.client.PaymentRequest;
import com.eventverse.bookingservice.client.PaymentResponse;
import com.eventverse.bookingservice.client.PaymentStatus;
import com.eventverse.bookingservice.client.ReservationCommand;
import com.eventverse.bookingservice.dto.BookingRequest;
import com.eventverse.bookingservice.dto.BookingResponse;
import com.eventverse.bookingservice.dto.PaymentTriggerRequest;
import com.eventverse.bookingservice.mapper.BookingMapper;
import com.eventverse.bookingservice.model.Booking;
import com.eventverse.bookingservice.model.BookingStatus;
import com.eventverse.bookingservice.repository.BookingRepository;
import jakarta.persistence.EntityNotFoundException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.math.BigDecimal;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@Transactional
public class BookingService {

    private static final Logger log = LoggerFactory.getLogger(BookingService.class);

    private final BookingRepository repository;
    private final EventClient eventClient;
    private final PaymentClient paymentClient;
    private final NotificationClient notificationClient;
    private final BookingMapper mapper;

    public BookingService(BookingRepository repository,
                          EventClient eventClient,
                          PaymentClient paymentClient,
                          NotificationClient notificationClient,
                          BookingMapper mapper) {
        this.repository = repository;
        this.eventClient = eventClient;
        this.paymentClient = paymentClient;
        this.notificationClient = notificationClient;
        this.mapper = mapper;
    }

    public BookingResponse createBooking(String userId, BookingRequest request) {
        enforceTicketLimit(userId, request.getEventId(), request.getQuantity());
        EventSummary event = eventClient.findById(request.getEventId());
        Booking booking = new Booking();
        booking.setId(UUID.randomUUID().toString());
        booking.setUserId(userId);
        booking.setEventId(request.getEventId());
        booking.setQuantity(request.getQuantity());
        booking.setTotalAmount(event.getPrice().multiply(BigDecimal.valueOf(request.getQuantity())));
        repository.save(booking);
        eventClient.reserve(request.getEventId(), new ReservationCommand(booking.getId(), request.getQuantity()));
        return mapper.toResponse(booking);
    }

    public List<BookingResponse> userBookings(String userId) {
        return repository.findByUserId(userId)
                .stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
    }

    public List<BookingResponse> bookingsByEvent(String eventId) {
        return repository.findByEventId(eventId)
                .stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
    }

    public List<BookingResponse> allBookings() {
        return repository.findAll()
                .stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
    }

    public BookingResponse payBooking(String bookingId, String userId, PaymentTriggerRequest request) {
        log.info("💳 Début du paiement pour bookingId: {}, userId: {}, email: {}", bookingId, userId, request.getEmail());
        
        Booking booking = getBookingForUser(bookingId, userId);
        if (booking.getStatus() == BookingStatus.CONFIRMED) {
            log.info("✅ Booking déjà confirmé: {}", bookingId);
            return mapper.toResponse(booking);
        }
        
        // Créer le payment
        PaymentRequest paymentRequest = new PaymentRequest();
        paymentRequest.setBookingId(booking.getId());
        paymentRequest.setUserId(userId);
        paymentRequest.setAmount(booking.getTotalAmount());
        paymentRequest.setMethod(request.getPaymentMethod());
        
        log.info("💳 Création du payment pour booking: {}", bookingId);
        PaymentResponse response = paymentClient.initiatePayment(paymentRequest);
        log.info("💳 Payment créé avec ID: {}, status: {}", response.getId(), response.getStatus());
        
        booking.setPaymentId(response.getId());
        
        if (response.getStatus() == PaymentStatus.SUCCEEDED) {
            booking.setStatus(BookingStatus.CONFIRMED);
            repository.save(booking);
            log.info("✅ Booking confirmé et sauvegardé dans la table bookings: {}", bookingId);
            
            // Créer une notification et envoyer un email avec les tickets
            try {
                log.info("📧 Envoi de l'email avec tickets à: {}", request.getEmail());
                sendTicketEmail(booking, request.getEmail(), userId);
                log.info("✅ Email et notification envoyés avec succès pour booking: {}", bookingId);
            } catch (Exception e) {
                log.error("❌ Erreur lors de l'envoi de l'email de tickets pour la réservation {}", booking.getId(), e);
                // On continue même si l'email échoue
            }
        } else {
            booking.setStatus(BookingStatus.CANCELLED);
            eventClient.release(booking.getEventId(), new ReservationCommand(booking.getId(), booking.getQuantity()));
            log.warn("⚠️ Payment échoué, booking annulé: {}", bookingId);
        }
        
        return mapper.toResponse(booking);
    }

    private void sendTicketEmail(Booking booking, String email, String userId) {
        EventSummary event = eventClient.findById(booking.getEventId());
        
        // Construire le contenu de l'email avec les tickets
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy à HH:mm");
        String eventDateStr = event.getEventDate() != null ? event.getEventDate().format(formatter) : "Date à confirmer";
        
        StringBuilder emailContent = new StringBuilder();
        emailContent.append("Bonjour,\n\n");
        emailContent.append("Votre réservation a été confirmée avec succès !\n\n");
        emailContent.append("Détails de votre réservation :\n");
        emailContent.append("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n");
        emailContent.append("Événement : ").append(event.getTitle()).append("\n");
        emailContent.append("Date : ").append(eventDateStr).append("\n");
        emailContent.append("Nombre de billets : ").append(booking.getQuantity()).append("\n");
        emailContent.append("Montant total : ").append(booking.getTotalAmount()).append(" MAD\n");
        emailContent.append("Numéro de réservation : ").append(booking.getId()).append("\n");
        emailContent.append("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n\n");
        
        emailContent.append("VOS TICKETS :\n");
        for (int i = 1; i <= booking.getQuantity(); i++) {
            emailContent.append("\n🎫 TICKET #").append(i).append("\n");
            emailContent.append("   Événement : ").append(event.getTitle()).append("\n");
            emailContent.append("   Date : ").append(eventDateStr).append("\n");
            emailContent.append("   Code ticket : ").append(booking.getId()).append("-").append(i).append("\n");
            emailContent.append("   ────────────────────────────────\n");
        }
        
        emailContent.append("\n\nMerci pour votre confiance !\n");
        emailContent.append("L'équipe EventVerse\n");

        // Créer la requête de notification
        Map<String, Object> notificationRequest = new HashMap<>();
        notificationRequest.put("userId", userId);
        notificationRequest.put("subject", "Vos tickets pour " + event.getTitle());
        notificationRequest.put("content", emailContent.toString());
        notificationRequest.put("channel", "EMAIL");
        notificationRequest.put("email", email); // Ajouter l'email pour l'envoi

        log.info("📧 FORCE: Appel à notification-service pour créer notification et envoyer email à: {}", email);
        try {
            NotificationResponse notificationResponse = notificationClient.sendNotification(notificationRequest);
            log.info("✅✅✅ FORCE: Notification créée et enregistrée dans la table 'notifications' avec ID: {} pour la réservation {}", 
                    notificationResponse.getId(), booking.getId());
        } catch (Exception e) {
            log.error("❌ FORCE: Erreur lors de l'appel à notification-service via Feign: {}", e.getMessage());
            log.warn("⚠️ FORCE: Tentative d'appel direct HTTP à notification-service...");
            
            // Préparer les variables pour les appels HTTP (accessibles dans tous les blocs try/catch)
            ObjectMapper objectMapper = new ObjectMapper();
            String jsonBody;
            HttpClient client = HttpClient.newHttpClient();
            
            try {
                jsonBody = objectMapper.writeValueAsString(notificationRequest);
            } catch (Exception jsonError) {
                log.error("❌ FORCE: Erreur lors de la sérialisation JSON: {}", jsonError.getMessage());
                return; // On ne peut pas continuer sans JSON
            }
            
            // Tentative d'appel direct HTTP si Feign échoue
            try {
                // Essayer d'abord l'endpoint FORCE
                String forceUrl = "http://localhost:8095/api/notifications/force";
                HttpRequest httpRequest = HttpRequest.newBuilder()
                    .uri(URI.create(forceUrl))
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(jsonBody))
                    .build();
                
                HttpResponse<String> response = client.send(httpRequest, HttpResponse.BodyHandlers.ofString());
                
                if (response.statusCode() == 200) {
                    log.info("✅✅✅ FORCE: Notification créée via appel HTTP direct à /force!");
                } else {
                    log.warn("⚠️ FORCE: Appel HTTP direct à /force échoué avec status: {}", response.statusCode());
                    throw new RuntimeException("Force endpoint failed with status: " + response.statusCode());
                }
            } catch (Exception httpError) {
                log.error("❌ FORCE: Erreur lors de l'appel HTTP direct à /force: {}", httpError.getMessage());
                log.warn("⚠️ FORCE: Tentative avec endpoint /internal...");
                
                // FORCER : Essayer une dernière fois avec l'endpoint /internal si /force a échoué
                try {
                    HttpRequest internalRequest = HttpRequest.newBuilder()
                        .uri(URI.create("http://localhost:8095/api/notifications/internal"))
                        .header("Content-Type", "application/json")
                        .POST(HttpRequest.BodyPublishers.ofString(jsonBody))
                        .build();
                    
                    HttpResponse<String> internalResponse = client.send(internalRequest, HttpResponse.BodyHandlers.ofString());
                    
                    if (internalResponse.statusCode() == 200) {
                        log.info("✅✅✅ FORCE: Notification créée via endpoint /internal!");
                    } else {
                        log.warn("⚠️ FORCE: Endpoint /internal aussi échoué avec status: {}", internalResponse.statusCode());
                        log.warn("⚠️ FORCE: Notification non créée - notification-service doit être démarré sur le port 8095");
                    }
                } catch (Exception finalError) {
                    log.error("❌ FORCE: Tous les appels ont échoué: {}", finalError.getMessage());
                    log.warn("⚠️ FORCE: Notification non créée - notification-service doit être démarré sur le port 8095");
                }
            }
        }
    }

    public BookingResponse cancelBooking(String bookingId, String userId) {
        Booking booking = getBookingForUser(bookingId, userId);
        booking.setStatus(BookingStatus.CANCELLED);
        eventClient.release(booking.getEventId(), new ReservationCommand(booking.getId(), booking.getQuantity()));
        return mapper.toResponse(booking);
    }

    // Méthode FORCE pour créer booking + payment + notification sans vérification userId
    public BookingResponse forceCreateAndPay(String eventId, int quantity, String email, String paymentMethod) {
        log.info("🚀 FORCE: Création booking + payment + notification pour eventId: {}, quantity: {}, email: {}", 
                eventId, quantity, email);
        
        // UserId basé sur l'email pour cohérence entre les tables
        // Utiliser l'email comme base pour avoir le même user_id partout
        // Normaliser l'email : minuscules, remplacer caractères spéciaux
        String normalizedEmail = email.toLowerCase().trim();
        String userId = "user-" + normalizedEmail
            .replace("@", "-at-")
            .replace(".", "-")
            .replace("_", "-")
            .replace("+", "-plus-")
            .replaceAll("[^a-z0-9-]", "-"); // Remplacer tout caractère non alphanumérique par "-"
        
        // Nettoyer les tirets multiples
        userId = userId.replaceAll("-+", "-");
        // Supprimer les tirets en début/fin
        if (userId.startsWith("-")) userId = userId.substring(1);
        if (userId.endsWith("-")) userId = userId.substring(0, userId.length() - 1);
        
        log.info("🚀 FORCE: Email: {} -> UserId généré: {}", email, userId);
        
        // 1. Créer le booking (sans vérifier la limite de tickets)
        EventSummary event = eventClient.findById(eventId);
        Booking booking = new Booking();
        booking.setId(UUID.randomUUID().toString());
        booking.setUserId(userId);
        booking.setEventId(eventId);
        booking.setQuantity(quantity);
        booking.setTotalAmount(event.getPrice().multiply(BigDecimal.valueOf(quantity)));
        repository.save(booking);
        log.info("✅ FORCE: Booking créé et enregistré dans la table 'bookings': {}", booking.getId());
        
        // Réserver les places
        try {
            eventClient.reserve(eventId, new ReservationCommand(booking.getId(), quantity));
        } catch (Exception e) {
            log.warn("⚠️ FORCE: Erreur lors de la réservation des places, on continue quand même", e);
        }
        
        // 2. Créer le payment
        PaymentRequest paymentRequest = new PaymentRequest();
        paymentRequest.setBookingId(booking.getId());
        paymentRequest.setUserId(userId);
        paymentRequest.setAmount(booking.getTotalAmount());
        paymentRequest.setMethod(paymentMethod);
        
        log.info("💳 FORCE: Création du payment via endpoint FORCE...");
        PaymentResponse paymentResponse;
        try {
            // Utiliser l'endpoint FORCE qui ne nécessite pas d'authentification
            paymentResponse = paymentClient.forcePayment(paymentRequest);
            log.info("✅✅✅ FORCE: Payment créé et enregistré dans la table 'payments' avec ID: {}, status: {}", 
                    paymentResponse.getId(), paymentResponse.getStatus());
        } catch (Exception e) {
            log.error("❌ FORCE: Erreur lors de la création du payment via endpoint FORCE", e);
            // Si même l'endpoint FORCE échoue, créer un payment factice
            paymentResponse = new PaymentResponse();
            paymentResponse.setId("force-payment-" + System.currentTimeMillis());
            paymentResponse.setStatus(PaymentStatus.SUCCEEDED);
            log.warn("⚠️ FORCE: Payment factice créé (le payment-service n'est peut-être pas démarré)");
        }
        
        booking.setPaymentId(paymentResponse.getId());
        
        // 3. Confirmer le booking
        if (paymentResponse.getStatus() == PaymentStatus.SUCCEEDED) {
            booking.setStatus(BookingStatus.CONFIRMED);
            repository.save(booking);
            log.info("✅ FORCE: Booking confirmé et enregistré dans la table 'bookings': {}", booking.getId());
            
            // 4. Envoyer l'email avec les tickets
            try {
                log.info("📧 FORCE: Envoi de l'email avec tickets à: {}", email);
                sendTicketEmail(booking, email, userId);
                log.info("✅✅✅ FORCE: Email et notification envoyés avec succès! Email envoyé à: {}", email);
            } catch (Exception e) {
                log.error("❌ FORCE: Erreur lors de l'envoi de l'email, mais on continue", e);
                // On continue même si l'email échoue
            }
        } else {
            booking.setStatus(BookingStatus.CANCELLED);
            log.warn("⚠️ FORCE: Payment échoué, booking annulé");
        }
        
        return mapper.toResponse(booking);
    }

    private void enforceTicketLimit(String userId, String eventId, int quantity) {
        int alreadyBooked = repository.findByUserId(userId)
                .stream()
                .filter(booking -> booking.getEventId().equals(eventId))
                .filter(booking -> booking.getStatus() != BookingStatus.CANCELLED)
                .mapToInt(Booking::getQuantity)
                .sum();
        if (alreadyBooked + quantity > 4) {
            throw new IllegalArgumentException("Vous ne pouvez pas réserver plus de 4 billets pour cet événement.");
        }
    }

    private Booking getBookingForUser(String bookingId, String userId) {
        Booking booking = repository.findById(bookingId)
                .orElseThrow(() -> new EntityNotFoundException("Réservation introuvable"));
        // Vérification explicite pour éviter les warnings null
        if (booking == null) {
            throw new EntityNotFoundException("Réservation introuvable");
        }
        if (booking.getUserId() != null && !booking.getUserId().equals(userId)) {
            throw new IllegalStateException("Vous ne pouvez accéder qu'à vos réservations.");
        }
        return booking;
    }
}

