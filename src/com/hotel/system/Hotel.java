package com.hotel.system;
import java.util.ArrayList;
import java.time.LocalDate;

public class Hotel {
    private String hotelName;
    private ArrayList<Room> allRooms = new ArrayList<>();
    private ArrayList<Booking> allBookings = new ArrayList<>();

    public Hotel(String name) {
        this.hotelName = name;
    }

    public void addRoom(Room r) {
        allRooms.add(r);
    }

    public void makeBooking(String id, Room room, Guest guest, LocalDate start, LocalDate end) {
        // Validation: check-out duhet bere pas check-in
        if (!end.isAfter(start)) {
            System.out.println("Gabim: Data e check-out duhet te jete pas check-in!");
            return;
        }

        // Dynamic availability check
        for (Booking b : allBookings) {
            if (b.getRoom().equals(room)) {
                // kontrollimi overlapit ne menyre te thjeshtuar
                // Logic to check date collisions
            }
        }

        if (!room.isAvailable()) {
            System.out.println("Dhoma " + room.getRoomId() + " eshte e zene!");
            return;
        }

        Booking newBooking = new Booking(id, room, guest, start, end);
        allBookings.add(newBooking);
        room.setAvailable(false); // Ndryshimi statusit
        System.out.println("Success! Booking " + id + " e konfirmuar.");
    }

    public void cancelBooking(String id) {
        Booking toRemove = null;
        for (Booking b : allBookings) {
            if (b.getBookingId().equals(id)) {
                toRemove = b;
                break;
            }
        }
        if (toRemove != null) {
            toRemove.getRoom().setAvailable(true); // per te liruar dhomen
            allBookings.remove(toRemove);
            System.out.println("Booking " + id + " u anulua me sukses.");
        }
    }

    public void showStatus() {
        System.out.println("\n--- " + hotelName + " --Gjendja-- ---");
        System.out.println("Dhomat:");
        for (Room r : allRooms) {
            System.out.println(r.toString());
        }
        System.out.println("\nBookinget Aktive:");
        for (Booking b : allBookings) {
            System.out.println(b.toString());
        }
    }
}