package com.hotel.system;

public class LaundryService {

    // Requirement 11
    public void checkLaundryWeight(double weight) {
        if (weight > 20.0) {
            System.out.println("Weight exceeds 20kg. Extra charges apply.");
        } else {
            System.out.println("Weight within limits.");
        }
    }
}