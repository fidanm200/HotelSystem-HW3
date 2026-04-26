package com.hotel.system;

public class RoomService {

    // Requirement 12
    public void completeSteps(char[] markers) {
        int i = 0;
        while (i < markers.length) {
            markers[i] = 'X';
            i++;
        }
    }
}