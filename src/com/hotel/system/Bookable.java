package com.hotel.system;

public interface Bookable {
    void book(String date);
    boolean isBooked(String date);

}
