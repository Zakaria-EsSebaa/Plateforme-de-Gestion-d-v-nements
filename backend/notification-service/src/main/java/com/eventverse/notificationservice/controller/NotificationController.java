package com.eventverse.notificationservice.controller;

import com.eventverse.notificationservice.dto.NotificationRequest;
import com.eventverse.notificationservice.dto.NotificationResponse;
import com.eventverse.notificationservice.service.NotificationService;
import com.eventverse.security.jwt.JwtService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
public class NotificationController {

    private static final Logger log = LoggerFactory.getLogger(NotificationController.class);
    private final NotificationService notificationService;

    public NotificationController(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @PostMapping("/notifications")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public ResponseEntity<NotificationResponse> send(@Valid @RequestBody NotificationRequest request) {
        return ResponseEntity.ok(notificationService.send(request));
    }

    @PostMapping("/notifications/internal")
    public ResponseEntity<NotificationResponse> sendInternal(@RequestBody java.util.Map<String, Object> request) {
        return ResponseEntity.ok(notificationService.sendFromMap(request));
    }

    // ENDPOINT FORCE - SANS authentification pour forcer la création
    @PostMapping("/notifications/force")
    public ResponseEntity<NotificationResponse> forceNotification(@RequestBody java.util.Map<String, Object> request) {
        log.info("🚀 FORCE: Création notification forcée - userId: {}, email: {}", 
                request.get("userId"), request.get("email"));
        NotificationResponse response = notificationService.sendFromMap(request);
        log.info("✅✅✅ FORCE: Notification créée et enregistrée dans la table 'notifications' avec ID: {}", response.getId());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/notifications/me")
    @PreAuthorize("hasAuthority('ROLE_USER')")
    public ResponseEntity<List<NotificationResponse>> myNotifications(
            @RequestAttribute(name = JwtService.CLAIM_USER_ID) String userId) {
        return ResponseEntity.ok(notificationService.byUser(userId));
    }

    @GetMapping("/admin/notifications")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public ResponseEntity<List<NotificationResponse>> all() {
        return ResponseEntity.ok(notificationService.all());
    }
}

