package com.voidmain.fleet.model;

public class Bike extends Vehicle {
    private static final double HELMET_FEE_FLAT = 5.0;

    public Bike(String vehicleId, String model, double baseDailyRate) {
        super(vehicleId, model, baseDailyRate);
    }

    @Override
    public String getCategory() {
        return "Bike";
    }

    @Override
    public double calculateFare(int days) {
        if (days <= 0) {
            throw new IllegalArgumentException("Rental days must be greater than zero.");
        }
        return (getBaseDailyRate() * days) + HELMET_FEE_FLAT;
    }
}