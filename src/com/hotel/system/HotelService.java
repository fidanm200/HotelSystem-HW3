package com.hotel.system;

public abstract class HotelService implements Chargeable {
    protected String serviceId;
    protected String description;
    protected double baseCost;

    public HotelService(String serviceId, String description, double baseCost) {
        this.serviceId = serviceId;
        this.description = description;
        this.baseCost = baseCost;
    }
    //Kjo metode do te kalkuloj pagesat vecmas
    public abstract double calculateFinalCost();

    @Override
    public double getFinalCost() {
        return calculateFinalCost();
    }

    public static void applyTierDiscounts(double[] costs, char[] tiers) {
        if (costs.length != tiers.length) {
            System.out.println("Gabim: Array-t nuk kane gjatesi te njejte!");
            return;
        }

        for (int i = 0; i < costs.length; i++) {
            double originalCost = costs[i];
            double finalCost = originalCost;

            switch (tiers[i]) {
                case 'A':
                    finalCost = originalCost * 0.90;
                    break;
                case 'B':
                    finalCost = originalCost * 0.80;
                    break;
                case 'C':
                    finalCost = originalCost * 0.70;
                    break;
                default:
                    System.out.println("Kodi i panjohur: " + tiers[i]);
                    continue;
            }
            System.out.println("Origjinale: " + originalCost + " | Me Zbritje: " + finalCost);
        }
    }
}