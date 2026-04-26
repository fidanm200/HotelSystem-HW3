package com.hotel.system;

public class Room implements Bookable {

    // variablat nga homework1
    private int roomNumber;
    private String roomType;
    private double price;
    private boolean isOccupied; // New variable for Homework 2
    private int bedCount;
    private Guest guest;

    public Room(int roomNumber, String roomType, double price) {
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.price = price;
        this.isOccupied = false;
    }

    // metoda nga Bookable interface
    @Override
    public void book(String date) {
        this.isOccupied = true;
        System.out.println("Dhoma " + roomNumber + " tani me eshte e rezervuar per " + date);
    }

    // Bookable interface
    @Override
    public boolean isBooked(String date) {
        return isOccupied;
    }

    // getter i thjesht i perdorur edhe ne homework1
    public  double getPrice() {
        return price;
    }

    public boolean hasThreeDayVacancy(boolean[] occupancy) {
        int count = 0;
        for (int i = 0; i < occupancy.length; i++) {
            if (occupancy[i] == false) {
                count++;
                if (count >= 3) return true;
            } else {
                count = 0;
            }
        }
        return false;
    }
    public int getBedCount() { return this.bedCount; }
    public int getRoomNumber() { return this.roomNumber; }
    public Guest getGuest() { return this.guest; }
}
