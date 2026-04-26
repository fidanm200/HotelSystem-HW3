package com.hotel.system;

public class DuplicateGuestBookingException extends Exception {
    public DuplicateGuestBookingException(String message) {
        super(message);
    }
}