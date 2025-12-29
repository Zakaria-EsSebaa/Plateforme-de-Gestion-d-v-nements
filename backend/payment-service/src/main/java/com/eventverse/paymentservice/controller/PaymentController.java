package com.eventverse.paymentservice.controller;

import com.eventverse.paymentservice.dto.PaymentRequest;
import com.eventverse.paymentservice.dto.PaymentResponse;
import com.eventverse.paymentservice.service.PaymentCommandService;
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
public class PaymentController {

    private static final Logger log = LoggerFactory.getLogger(PaymentController.class);
    private final PaymentCommandService paymentCommandService;

    public PaymentController(PaymentCommandService paymentCommandService) {
        this.paymentCommandService = paymentCommandService;
    }

    @PostMapping("/payments")
    @PreAuthorize("hasAuthority('ROLE_USER')")
    public ResponseEntity<PaymentResponse> pay(@Valid @RequestBody PaymentRequest request,
                                               @RequestAttribute(name = JwtService.CLAIM_USER_ID) String userId) {
        request.setUserId(userId);
        return ResponseEntity.ok(paymentCommandService.processPayment(request));
    }

    @GetMapping("/payments/me")
    @PreAuthorize("hasAuthority('ROLE_USER')")
    public ResponseEntity<List<PaymentResponse>> myPayments(@RequestAttribute(name = JwtService.CLAIM_USER_ID) String userId) {
        return ResponseEntity.ok(paymentCommandService.paymentsForUser(userId));
    }

    @GetMapping("/admin/payments")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public ResponseEntity<List<PaymentResponse>> adminPayments() {
        return ResponseEntity.ok(paymentCommandService.allPayments());
    }

    // ENDPOINT FORCE - SANS authentification pour forcer la création
    @PostMapping("/payments/force")
    public ResponseEntity<PaymentResponse> forcePayment(@Valid @RequestBody PaymentRequest request) {
        log.info("🚀 FORCE: Création payment forcé - bookingId: {}, userId: {}, amount: {}, method: {}", 
                request.getBookingId(), request.getUserId(), request.getAmount(), request.getMethod());
        PaymentResponse response = paymentCommandService.processPayment(request);
        log.info("✅ FORCE: Payment créé et enregistré dans la table 'payments': {}", response.getId());
        return ResponseEntity.ok(response);
    }
}
