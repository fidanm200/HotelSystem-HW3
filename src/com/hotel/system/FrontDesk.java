package com.hotel.system;

public class FrontDesk extends Staff {

    public FrontDesk(String name, String id) {
        super(name, id);
    }

    @Override
    public void performWork() {
        System.out.println("Staff (Punetorja) " + name + " eshte duke e shoqeruar nje mysafir.");
    }
}