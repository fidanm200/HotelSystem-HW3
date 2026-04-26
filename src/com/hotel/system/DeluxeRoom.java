package com.hotel.system;

public class DeluxeRoom extends Room {

    public DeluxeRoom(int roomNumber, String roomType, double price) {
        super(roomNumber, roomType, price);
    }

    // Requirement 10
    public boolean checkOverCapacity(int[] dailyOccupants, int maxBeds) {
        for (int count : dailyOccupants) {
            if (count > maxBeds) {
                return true;
            }
        }
        return false;
    }
}