package com.hotel.system;

public class InvalidBookingDatesException extends Exception {
    public InvalidBookingDatesException(String message) {
        super(message);
    }
}