package com.hotel.system;
import java.util.ArrayList;
import java.util.List;


public class Hotel {
    private List<Booking> allBookings = new ArrayList<>();

    // UPDATE: shtova 'throws InvalidBookingException'
    public void makeBooking(String id, Room room, Guest guest, int nights) throws InvalidBookingException {

        // Check if room is booked
        if (room.isBooked("z.Fidan Memishi")) {
            throw new InvalidBookingException("Bookingu deshton: Dhoma " + room.getPrice() + " tashme eshte e zene!");
        }

        Booking newBooking = new Booking(guest, room, nights);
        allBookings.add(newBooking);

        room.book("Fidan Memishi");

        System.out.println("Me sukses! Rezervimi per " + guest.getName() + " u konfirmua.");
    }

    public void addRoom(Room room) {
        System.out.println("Dhoma " + room.getRoomNumber() + " eshte regjistruar ne sistemin e hotelit.");
    }

    // UPDATE: Changed name and parameters to match Main.java
    public void checkRoomCapacity(Room room, int maxLimit) throws RoomCapacityExceededException {
        if (room.getBedCount() > maxLimit) {
            throw new RoomCapacityExceededException("Dhoma " + room.getRoomNumber() + " ka tejkaluar kapacitetin!");
        } else {
            System.out.println("Kapaciteti i dhomes " + room.getRoomNumber() + " eshte ne rregull.");
        }
    }

    public void checkDuplicateBookings(Room[] rooms) throws DuplicateGuestBookingException {
        for (int i = 0; i < rooms.length; i++) {
            for (int j = i + 1; j < rooms.length; j++) {
                if (rooms[i].getGuest() != null && rooms[j].getGuest() != null) {
                    if (rooms[i].getGuest().getId() == rooms[j].getGuest().getId()) {
                        throw new DuplicateGuestBookingException("Conflict! Guest ID: " + rooms[i].getGuest().getId());
                    }
                }
            }
        }
    }
}
