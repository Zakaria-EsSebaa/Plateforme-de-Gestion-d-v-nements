package com.eventverse.bookingservice.client;

public class ReservationCommand {

    private String bookingId;
    private int quantity;

    public ReservationCommand() {
    }

    public ReservationCommand(String bookingId, int quantity) {
        this.bookingId = bookingId;
        this.quantity = quantity;
    }

    public String getBookingId() {
        return bookingId;
    }

    public void setBookingId(String bookingId) {
        this.bookingId = bookingId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}

