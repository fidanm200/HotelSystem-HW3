package com.hotel.system;

public abstract class Staff {
    protected String name;
    protected String id;

    public Staff(String name, String id) {
        this.name = name;
        this.id = id;
    }

    public abstract void performWork();

    public int getTopTaskIndex(int[] priorities) {
        int bestIndex = 0;
        for (int i = 1; i < priorities.length; i++) {
            if (priorities[i] < priorities[bestIndex]) {
                bestIndex = i;
            }
        }
        return bestIndex;
    }
}