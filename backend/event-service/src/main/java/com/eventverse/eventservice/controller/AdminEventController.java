package com.eventverse.eventservice.controller;

import com.eventverse.eventservice.dto.EventRequest;
import com.eventverse.eventservice.dto.EventResponse;
import com.eventverse.eventservice.dto.StatusUpdateRequest;
import com.eventverse.eventservice.service.EventService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/admin/events")
// Sécurité désactivée pour développement
public class AdminEventController {

    private final EventService eventService;

    public AdminEventController(EventService eventService) {
        this.eventService = eventService;
    }

    @GetMapping
    public ResponseEntity<List<EventResponse>> allEvents() {
        return ResponseEntity.ok(eventService.adminEvents());
    }

    @PutMapping("/{eventId}")
    public ResponseEntity<EventResponse> adminUpdate(@PathVariable String eventId,
                                                     @Valid @RequestBody EventRequest request) {
        return ResponseEntity.ok(eventService.updateEvent(eventId, request, null, true));
    }

    @PutMapping("/{eventId}/status")
    public ResponseEntity<EventResponse> updateStatus(@PathVariable String eventId,
                                                      @Valid @RequestBody StatusUpdateRequest request) {
        return ResponseEntity.ok(eventService.updateStatus(eventId, request.getStatus()));
    }
}

