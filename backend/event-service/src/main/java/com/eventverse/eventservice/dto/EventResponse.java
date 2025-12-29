package com.eventverse.eventservice.dto;

import com.eventverse.eventservice.model.EventStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class EventResponse {
    private String id;
    private String organizerId;
    private String title;
    private String description;
    private String category;
    private String location;
    private LocalDateTime eventDate;
    private int capacity;
    private int remainingSeats;
    private BigDecimal price;
    private EventStatus status;

    public EventResponse() {
    }

    public EventResponse(String id, String organizerId, String title, String description, String category,
                         String location, LocalDateTime eventDate, int capacity, int remainingSeats,
                         BigDecimal price, EventStatus status) {
        this.id = id;
        this.organizerId = organizerId;
        this.title = title;
        this.description = description;
        this.category = category;
        this.location = location;
        this.eventDate = eventDate;
        this.capacity = capacity;
        this.remainingSeats = remainingSeats;
        this.price = price;
        this.status = status;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getOrganizerId() {
        return organizerId;
    }

    public void setOrganizerId(String organizerId) {
        this.organizerId = organizerId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public LocalDateTime getEventDate() {
        return eventDate;
    }

    public void setEventDate(LocalDateTime eventDate) {
        this.eventDate = eventDate;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public int getRemainingSeats() {
        return remainingSeats;
    }

    public void setRemainingSeats(int remainingSeats) {
        this.remainingSeats = remainingSeats;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public EventStatus getStatus() {
        return status;
    }

    public void setStatus(EventStatus status) {
        this.status = status;
    }
}

