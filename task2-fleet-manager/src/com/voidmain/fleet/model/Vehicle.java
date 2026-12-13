package com.voidmain.fleet.model;

import com.voidmain.fleet.exception.BookingException;

public abstract class Vehicle implements Billable {
    private final String vehicleId;
    private final String model;
    private final double baseDailyRate;
    private boolean available;

    protected Vehicle(String vehicleId, String model, double baseDailyRate) {
        if (vehicleId == null || vehicleId.isBlank()) {
            throw new IllegalArgumentException("Vehicle ID cannot be empty.");
        }
        if (baseDailyRate <= 0) {
            throw new IllegalArgumentException("Daily rate must be positive.");
        }
        this.vehicleId = vehicleId;
        this.model = model;
        this.baseDailyRate = baseDailyRate;
        this.available = true;
    }

    public String getVehicleId() {
        return vehicleId;
    }

    public String getModel() {
        return model;
    }

    public double getBaseDailyRate() {
        return baseDailyRate;
    }

    public boolean isAvailable() {
        return available;
    }

    public void book() throws BookingException {
        if (!available) {
            throw new BookingException("Vehicle " + vehicleId + " is already booked.");
        }
        available = false;
    }

    public void release() {
        available = true;
    }

    public abstract String getCategory();

    @Override
    public String toString() {
        return String.format("[%s] %s (%s) - $%.2f/day | Available: %s",
                getCategory(), model, vehicleId, baseDailyRate, available ? "Yes" : "No");
    }
}