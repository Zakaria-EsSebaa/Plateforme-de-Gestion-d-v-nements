package com.eventverse.bookingservice.controller;

import com.eventverse.bookingservice.dto.BookingResponse;
import com.eventverse.bookingservice.service.BookingService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

/**
 * Controller spécial pour FORCER la création de bookings/payments/notifications
 * SANS authentification - pour développement uniquement
 */
@RestController
@RequestMapping("/api/bookings/force")
public class ForceBookingController {

    private static final Logger log = LoggerFactory.getLogger(ForceBookingController.class);
    private final BookingService bookingService;

    public ForceBookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @PostMapping
    public ResponseEntity<Map<String, Object>> forceCreateBookingAndPayment(
            @Valid @RequestBody ForceBookingRequest request) {
        
        log.info("🚀 FORCE CREATE - EventId: {}, Quantity: {}, Email: {}, PaymentMethod: {}", 
                request.eventId, request.quantity, request.email, request.paymentMethod);
        
        try {
            // UTILISER LA MÉTHODE FORCE qui fait tout en une fois
            log.info("🚀 FORCE: Appel de forceCreateAndPay...");
            BookingResponse paidBooking = bookingService.forceCreateAndPay(
                request.eventId,
                request.quantity,
                request.email,
                request.paymentMethod
            );
            
            log.info("✅✅✅ FORCE: TOUT EST CRÉÉ - Booking: {}, Payment: {}, Status: {}", 
                    paidBooking.getId(), paidBooking.getPaymentId(), paidBooking.getStatus());
            
            // Retourner la réponse
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "✅✅✅ Booking, Payment et Notification créés avec succès! Email envoyé à: " + request.email);
            response.put("booking", paidBooking);
            response.put("email", request.email);
            
            return ResponseEntity.ok(response);
            
        } catch (Exception e) {
            log.error("❌ FORCE: Erreur lors de la création forcée", e);
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("success", false);
            errorResponse.put("error", e.getMessage());
            return ResponseEntity.status(500).body(errorResponse);
        }
    }

    // Classe interne pour la requête
    public static class ForceBookingRequest {
        public String eventId;
        public Integer quantity;
        public String email;
        public String paymentMethod;
    }
}

