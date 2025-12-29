package com.eventverse.bookingservice.controller;

import com.eventverse.bookingservice.dto.BookingRequest;
import com.eventverse.bookingservice.dto.BookingResponse;
import com.eventverse.bookingservice.dto.PaymentTriggerRequest;
import com.eventverse.bookingservice.service.BookingService;
import com.eventverse.security.jwt.JwtService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/bookings")
@PreAuthorize("hasAuthority('ROLE_USER')")
public class ClientBookingController {

    private final BookingService bookingService;

    public ClientBookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @GetMapping
    public ResponseEntity<List<BookingResponse>> myBookings(@RequestAttribute(name = JwtService.CLAIM_USER_ID) String userId) {
        return ResponseEntity.ok(bookingService.userBookings(userId));
    }

    @PostMapping
    public ResponseEntity<BookingResponse> create(@RequestAttribute(name = JwtService.CLAIM_USER_ID) String userId,
                                                  @Valid @RequestBody BookingRequest request) {
        return ResponseEntity.ok(bookingService.createBooking(userId, request));
    }

    @PostMapping("/{bookingId}/pay")
    public ResponseEntity<BookingResponse> pay(@PathVariable String bookingId,
                                               @RequestAttribute(name = JwtService.CLAIM_USER_ID) String userId,
                                               @Valid @RequestBody PaymentTriggerRequest request) {
        return ResponseEntity.ok(bookingService.payBooking(bookingId, userId, request));
    }

    @DeleteMapping("/{bookingId}")
    public ResponseEntity<BookingResponse> cancel(@PathVariable String bookingId,
                                                  @RequestAttribute(name = JwtService.CLAIM_USER_ID) String userId) {
        return ResponseEntity.ok(bookingService.cancelBooking(bookingId, userId));
    }
}

