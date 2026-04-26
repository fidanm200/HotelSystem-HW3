package com.hotel.system;

public class Guest {
    protected String name;
    protected String role;
    protected int id;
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

    public String buildGreeting(char[] template) {
        String msg = "";
        char firstLetter = this.role.charAt(0);
        for (char c : template) {
            if (c == '*') msg += firstLetter;
            else msg += c;
        }
        return "Hello " + this.name + ": " + msg;
    }


    public int getId() {
        return this.id;
    }
}
