package com.eventverse.notificationservice.dto;

import com.eventverse.notificationservice.model.NotificationChannel;

import java.time.LocalDateTime;

public class NotificationResponse {

    private String id;
    private String userId;
    private String subject;
    private String content;
    private NotificationChannel channel;
    private boolean delivered;
    private LocalDateTime createdAt;

    public NotificationResponse() {
    }

    public NotificationResponse(String id, String userId, String subject, String content,
                                NotificationChannel channel, boolean delivered, LocalDateTime createdAt) {
        this.id = id;
        this.userId = userId;
        this.subject = subject;
        this.content = content;
        this.channel = channel;
        this.delivered = delivered;
        this.createdAt = createdAt;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public NotificationChannel getChannel() {
        return channel;
    }

    public void setChannel(NotificationChannel channel) {
        this.channel = channel;
    }

    public boolean isDelivered() {
        return delivered;
    }

    public void setDelivered(boolean delivered) {
        this.delivered = delivered;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}

