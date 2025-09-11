package com.example.booking.model;

public final class Enums {
    private Enums() {}

    public enum BookingStatus {
        BOOKED,
        CHECKED_IN,
        COMPLETED,
        CANCELLED
    }

    public enum PaymentMode {
        CASH,
        CARD,
        UPI,
        NET_BANKING
    }
}

