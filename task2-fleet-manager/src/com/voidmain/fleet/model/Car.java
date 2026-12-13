package com.voidmain.fleet.model;

public class Car extends Vehicle {
    private static final double INSURANCE_PER_DAY = 12.0;

    public Car(String vehicleId, String model, double baseDailyRate) {
        super(vehicleId, model, baseDailyRate);
    }

    @Override
    public String getCategory() {
        return "Car";
    }

    @Override
    public double calculateFare(int days) {
        if (days <= 0) {
            throw new IllegalArgumentException("Rental days must be greater than zero.");
        }
        return (getBaseDailyRate() + INSURANCE_PER_DAY) * days;
    }
}