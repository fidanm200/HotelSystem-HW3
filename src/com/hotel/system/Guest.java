package com.hotel.system;

public class Guest {
    private String guestId;
    private String firstName;
    private String lastName;
    private String email;

    // Regjistron new guest
    public Guest(String guestId, String Emri, String Mbiemri, String email) {
       this.guestId = guestId;
        this.firstName = Emri;
        this.lastName = Mbiemri;
        this.email = email;
    }

    public String getFullName() {
        return firstName + " " + lastName;
    }

    @Override
    public String toString() {
        return "Mysaifir: " + getFullName() + " (" + email + ") ";
    }

    // shtova kt pjes qe klasat tjera ta ken te qarte
    public String getName() {
        return firstName + " " + lastName;
    }
}
