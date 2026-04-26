package com.hotel.system;

public class BookingManager {

    // Requirement 16
    public void printBookedUsers(Room[] rooms) {
        for (Room r : rooms) {
            if (r.getGuest() != null) {
                System.out.println("Room " + r.getRoomNumber() + " is booked by: " + r.getGuest().getName());
            }
        }
    }

    // Requirement 18
    public void validateDates(String[] checkIns, String[] checkOuts) throws InvalidBookingDatesException {
        for (int i = 0; i < checkIns.length; i++) {
            if (checkOuts[i].compareTo(checkIns[i]) <= 0) {
                throw new InvalidBookingDatesException("Invalid booking at index " + i);
            }
        }
    }
}