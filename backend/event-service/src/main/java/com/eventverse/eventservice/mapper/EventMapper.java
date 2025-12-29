package com.eventverse.eventservice.mapper;

import com.eventverse.eventservice.dto.EventRequest;
import com.eventverse.eventservice.dto.EventResponse;
import com.eventverse.eventservice.model.Event;
import org.springframework.stereotype.Component;

@Component
public class EventMapper {

    public EventResponse toResponse(Event event) {
        return new EventResponse(
                event.getId(),
                event.getOrganizerId(),
                event.getTitle(),
                event.getDescription(),
                event.getCategory(),
                event.getLocation(),
                event.getEventDate(),
                event.getCapacity(),
                event.getRemainingSeats(),
                event.getPrice(),
                event.getStatus()
        );
    }

    public void updateEntity(Event event, EventRequest request) {
        event.setTitle(request.getTitle());
        event.setDescription(request.getDescription());
        event.setCategory(request.getCategory());
        event.setLocation(request.getLocation());
        event.setEventDate(request.getEventDate());
        event.setCapacity(request.getCapacity());
        event.setRemainingSeats(Math.min(event.getRemainingSeats(), request.getCapacity()));
        event.setPrice(request.getPrice());
    }
}

