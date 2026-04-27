package com.hotel.system;

public class HousekeepingStaff extends Staff {

    public HousekeepingStaff(String name, String id) {
        super(name, id);
    }

    @Override
    public void performWork() {
        System.out.println("Housekeeping staff " + name + " jane duke pastruar dhomat.");
    }

    public int countDirtyRooms(char[] statuses) {
        int count = 0;
        for (char s : statuses) {
            if (s == 'D') {
                count++;
            }
        }
        return count;
    }
}