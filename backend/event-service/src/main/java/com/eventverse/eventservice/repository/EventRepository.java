package com.eventverse.eventservice.repository;

import com.eventverse.eventservice.model.Event;
import com.eventverse.eventservice.model.EventStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;

public interface EventRepository extends JpaRepository<Event, String> {
    List<Event> findByStatus(EventStatus status);
    List<Event> findByStatusIn(Collection<EventStatus> statuses);
    List<Event> findByOrganizerId(String organizerId);
    List<Event> findByEventDateAfter(LocalDateTime dateTime);
}

