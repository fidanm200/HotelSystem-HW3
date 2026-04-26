package com.hotel.system;

public class RoomCapacityExceededException extends Exception {
    public RoomCapacityExceededException(String message) {
        super(message);
    }
}