package com.hotel.system;

public abstract class HotelService implements Chargeable {
    protected String serviceId;
    protected String description;
    protected double baseCost;

    public HotelService(String serviceId, String description, double baseCost) {
        this.serviceId = serviceId;
        this.description = description;
        this.baseCost = baseCost;
    }
    //Kjo metode do te kalkuloj pagesat vecmas
    public abstract double calculateFinalCost();

    @Override
    public double getFinalCost() {
        return calculateFinalCost();
    }
}