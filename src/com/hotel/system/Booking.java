package com.hotel.system;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Booking {
    public String bookingId;
    public Room room;
    public Guest guest;
    public LocalDate checkIn;
    public LocalDate checkOut;

    public Booking(String id, Room room, Guest guest, LocalDate in, LocalDate out) {
        this.bookingId = id;
        this.room = room;
        this.guest = guest;
        this.checkIn = in;
        this.checkOut = out;
    }

    public String getBookingId() { return bookingId; }
    public Room getRoom() { return room; }

    public BigDecimal calculateTotal() {
        long nights = ChronoUnit.DAYS.between(checkIn, checkOut);
        return room.nightlyRate.multiply(BigDecimal.valueOf(nights));
    }

    @Override
    public String toString() {
        return "Booking ID: " + bookingId + " | Guest: " + guest.getFullName() +
                " | Room: " + room.getRoomId() + " | Date: " + checkIn + " to " + checkOut +
                " | Total: €" + calculateTotal();
    }
}