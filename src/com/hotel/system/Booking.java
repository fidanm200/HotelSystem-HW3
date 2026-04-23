package com.hotel.system;

public class Booking implements Chargeable {
    private Guest guest;
    private Room room;
    private int nights;
    private double totalAmount;

    public Booking(Guest guest, Room room, int nights) {
        this.guest = guest;
        this.room = room;
        this.nights = nights;
        // Simple calculation: nights * room price
        this.totalAmount = nights * room.getPrice();
    }

    @Override
    public double getFinalCost() {
        return totalAmount;
    }

    public void displayBooking() {
        System.out.println("Mysafiri: " + guest.getName());
        System.out.println("Dhoma: " + room.getPrice());
        System.out.println("Pagesa ne total: $" + getFinalCost());
    }
}