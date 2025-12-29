package com.eventverse.eventservice.controller;

import com.eventverse.eventservice.dto.ReservationUpdateRequest;
import com.eventverse.eventservice.service.EventService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/internal/events")
@PreAuthorize("hasAuthority('ROLE_ADMIN')")
public class InternalEventController {

    private final EventService eventService;

    public InternalEventController(EventService eventService) {
        this.eventService = eventService;
    }

    @PatchMapping("/{eventId}/reserve")
    public ResponseEntity<Void> reserve(@PathVariable String eventId,
                                        @RequestBody ReservationUpdateRequest request) {
        eventService.reserveSeats(eventId, request.getQuantity());
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{eventId}/release")
    public ResponseEntity<Void> release(@PathVariable String eventId,
                                        @RequestBody ReservationUpdateRequest request) {
        eventService.releaseSeats(eventId, request.getQuantity());
        return ResponseEntity.noContent().build();
    }
}

