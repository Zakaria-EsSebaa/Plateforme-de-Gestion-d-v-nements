package com.eventverse.eventservice.controller;

import com.eventverse.eventservice.dto.EventRequest;
import com.eventverse.eventservice.dto.EventResponse;
import com.eventverse.eventservice.service.EventService;
import com.eventverse.security.jwt.JwtService;
import jakarta.validation.Valid;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/organizer/events")
// Sécurité désactivée pour développement
public class OrganizerEventController {

    private final EventService eventService;
    private final JwtService jwtService;

    public OrganizerEventController(EventService eventService, JwtService jwtService) {
        this.eventService = eventService;
        this.jwtService = jwtService;
    }

    @GetMapping
    public ResponseEntity<List<EventResponse>> myEvents(@RequestHeader(HttpHeaders.AUTHORIZATION) String authorization) {
        String organizerId = extractOrganizerId(authorization);
        return ResponseEntity.ok(eventService.organizerEvents(organizerId));
    }

    @PostMapping
    public ResponseEntity<EventResponse> create(@RequestHeader(HttpHeaders.AUTHORIZATION) String authorization,
                                                @Valid @RequestBody EventRequest request) {
        String organizerId = extractOrganizerId(authorization);
        return ResponseEntity.ok(eventService.createEvent(request, organizerId));
    }

    @PutMapping("/{eventId}")
    public ResponseEntity<EventResponse> update(@PathVariable String eventId,
                                                @RequestHeader(HttpHeaders.AUTHORIZATION) String authorization,
                                                @Valid @RequestBody EventRequest request) {
        String organizerId = extractOrganizerId(authorization);
        // Vérification de propriété désactivée dans le service
        return ResponseEntity.ok(eventService.updateEvent(eventId, request, organizerId, false));
    }

    @DeleteMapping("/{eventId}")
    public ResponseEntity<Void> delete(@PathVariable String eventId,
                                       @RequestHeader(HttpHeaders.AUTHORIZATION) String authorization) {
        String organizerId = extractOrganizerId(authorization);
        // Vérification de propriété désactivée dans le service
        eventService.deleteEvent(eventId, organizerId, false);
        return ResponseEntity.noContent().build();
    }

    private String extractOrganizerId(String authorizationHeader) {
        return jwtService.extractUserIdFromHeader(authorizationHeader);
    }
}

