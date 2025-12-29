package com.eventverse.bookingservice.repository;

import com.eventverse.bookingservice.model.Booking;
import com.eventverse.bookingservice.model.BookingStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, String> {
    List<Booking> findByUserId(String userId);
    List<Booking> findByEventId(String eventId);
    List<Booking> findByStatus(BookingStatus status);
}

