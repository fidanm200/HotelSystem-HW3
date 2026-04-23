package com.hotel.system;

public class InvalidBookingException extends Exception {

    public InvalidBookingException() {
        super("Booking failed: The requested room is unavailable.");
    }

    public InvalidBookingException(String message) {
        super(message);
    }
}