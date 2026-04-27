package com.hotel.system;

public class Guest {
    protected String name;
    protected String role;
    protected int id;
    private String guestId;
    private String firstName;
    private String lastName;
    private String email;

    //  Shtohet 'String role' ne fund
    public Guest(String guestId, String Emri, String Mbiemri, String email, String role) {
        this.guestId = guestId;
        this.firstName = Emri;
        this.lastName = Mbiemri;
        this.email = email;
        this.role = role;
    }

    public String getFullName() {
        return firstName + " " + lastName;
    }

    @Override
    public String toString() {
        return "Mysafir: " + getFullName() + " (" + email + ") ";
    }

    public String getName() {
        return firstName + " " + lastName;
    }

    public String buildGreeting(char[] template) {
        if (this.role == null) return "Pershendetje " + this.firstName;

        StringBuilder sb = new StringBuilder();
        for (char c : template) {
            if (c == '*') {
                sb.append(this.role.charAt(0));
            } else {
                sb.append(c);
            }
        }
        return "Pershendetje " + this.firstName + ": " + sb.toString();
    }

    public int getId() {
        return this.id;
    }
}