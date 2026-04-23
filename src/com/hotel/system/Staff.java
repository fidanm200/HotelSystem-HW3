package com.hotel.system;

public abstract class Staff {
    protected String name;
    protected String id;

    public Staff(String name, String id) {
        this.name = name;
        this.id = id;
    }

    public abstract void performWork();
}