package com.hotel.system;
import java.math.BigDecimal;

public class Room {
    public String roomId; // ndryshim ne public per akses me te lehte
    public String roomType;
    public BigDecimal nightlyRate;
    private boolean isAvailable;

    public Room() {
        this.isAvailable = true;
    }

    public Room(String roomId, String roomType, BigDecimal nightlyRate) {
        this.roomId = roomId;
        this.roomType = roomType;
        this.nightlyRate = nightlyRate;
        this.isAvailable = true;
    }

    // Getters for controlled data access
    public String getRoomId() { return roomId; }
    public BigDecimal getNightlyRate() { return nightlyRate; }
    public boolean isAvailable() { return isAvailable; }

    public void setAvailable(boolean available) {
        this.isAvailable = available;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj instanceof Room) {
            return this.roomId.equals(((Room) obj).roomId);
        }
        return false;
    }

    @Override
    public String toString() {
        return "Dhoma: " + roomId + " (" + roomType + ") - €" + nightlyRate + " | Gjendja: " + (isAvailable ? "e lire" : "e zene");
    }
}