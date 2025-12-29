package com.eventverse.bookingservice.controller;

import com.eventverse.bookingservice.dto.BookingResponse;
import com.eventverse.bookingservice.service.BookingService;
import jakarta.validation.constraints.NotBlank;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/organizer/bookings")
@PreAuthorize("hasAuthority('ROLE_ORGANIZER')")
public class OrganizerBookingController {

    private final BookingService bookingService;

    public OrganizerBookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @GetMapping
    public ResponseEntity<List<BookingResponse>> bookingsByEvent(@RequestParam @NotBlank String eventId) {
        return ResponseEntity.ok(bookingService.bookingsByEvent(eventId));
    }
}

