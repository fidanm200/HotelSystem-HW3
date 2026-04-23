package com.hotel.system;

import java.util.ArrayList;
import java.util.List;

public class Hotel {
    private List<Booking> allBookings = new ArrayList<>();

    // UPDATE: shtova 'throws InvalidBookingException'
    public void makeBooking(String id, Room room, Guest guest, int nights) throws InvalidBookingException {

        // Check if room is booked
        if (room.isBooked("z.Fidan Memishi")) {
            // UPDATE: Throw the custom exception instead of just printing
            throw new InvalidBookingException("Bookingu deshton: Dhoma " + room.getPrice() + " tashme eshte e zene!");
        }

        Booking newBooking = new Booking(guest, room, nights);
        allBookings.add(newBooking);

        room.book("Fidan Memishi");

        System.out.println("Me sukses! Rezervimi per " + guest.getName() + " u konfirmua.");
    }

    public void addRoom(Room room) {
        System.out.println("Dhoma " + room.getPrice() + " eshte regjisturar ne sistemin e hotelit.");
    }
}