package com.eventverse.bookingservice.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "event-service")
public interface EventClient {

    @GetMapping("/api/events/{eventId}")
    EventSummary findById(@PathVariable("eventId") String eventId);

    @PatchMapping("/internal/events/{eventId}/reserve")
    void reserve(@PathVariable("eventId") String eventId, @RequestBody ReservationCommand command);

    @PatchMapping("/internal/events/{eventId}/release")
    void release(@PathVariable("eventId") String eventId, @RequestBody ReservationCommand command);
}

