package com.eventverse.paymentservice.service;

import com.eventverse.paymentservice.dto.PaymentRequest;
import com.eventverse.paymentservice.dto.PaymentResponse;
import com.eventverse.paymentservice.model.Payment;
import com.eventverse.paymentservice.model.PaymentStatus;
import com.eventverse.paymentservice.repository.PaymentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

@Service
@Transactional
public class PaymentCommandService {

    private final PaymentRepository repository;
    private final Random random = new Random();

    public PaymentCommandService(PaymentRepository repository) {
        this.repository = repository;
    }

    public PaymentResponse processPayment(PaymentRequest request) {
        Payment payment = new Payment();
        payment.setBookingId(request.getBookingId());
        payment.setUserId(request.getUserId());
        payment.setAmount(request.getAmount());
        payment.setMethod(request.getMethod());
        payment.setStatus(simulateGatewayResult());
        Payment saved = repository.save(payment);
        return toResponse(saved);
    }

    public List<PaymentResponse> paymentsForUser(String userId) {
        return repository.findByUserId(userId).stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public List<PaymentResponse> allPayments() {
        return repository.findAll().stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    private PaymentStatus simulateGatewayResult() {
        return random.nextInt(100) < 90 ? PaymentStatus.SUCCEEDED : PaymentStatus.FAILED;
    }

    private PaymentResponse toResponse(Payment payment) {
        return new PaymentResponse(
                payment.getId(),
                payment.getBookingId(),
                payment.getAmount(),
                payment.getStatus(),
                payment.getProcessedAt()
        );
    }
}

