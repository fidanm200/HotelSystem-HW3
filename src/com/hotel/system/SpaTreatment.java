package com.hotel.system;

public class SpaTreatment extends HotelService {

    public SpaTreatment(String id, String desc, double cost) {
        super(id, desc, cost);
    }

    @Override
    public double calculateFinalCost() {
        // Simple beginner logic: just add a flat $15 service fee
        double total = baseCost + 15.0;
        return total;
    }

    @Override
    public String toString() {
        return "Sherbimi Spa: " + description + " (ID: " + serviceId + ") Kushton $" + calculateFinalCost();
    }
}