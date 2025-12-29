package com.eventverse.bookingservice.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "payment-service")
public interface PaymentClient {

    @PostMapping("/api/payments")
    PaymentResponse initiatePayment(@RequestBody PaymentRequest request);

    // Endpoint FORCE - SANS authentification
    @PostMapping("/api/payments/force")
    PaymentResponse forcePayment(@RequestBody PaymentRequest request);
}

