package com.voidmain.fleet.service;

import com.voidmain.fleet.exception.BookingException;
import com.voidmain.fleet.model.Billable;
import com.voidmain.fleet.model.Vehicle;
import java.util.ArrayList;
import java.util.List;

public class FleetService {
    private final List<Vehicle> fleet = new ArrayList<>();

    public void addVehicle(Vehicle vehicle) {
        fleet.add(vehicle);
    }

    public List<Vehicle> getFleet() {
        return List.copyOf(fleet);
    }

    public double rentVehicle(String vehicleId, int days) throws BookingException {
        for (Vehicle v : fleet) {
            if (v.getVehicleId().equalsIgnoreCase(vehicleId)) {
                v.book();
                Billable billable = v;
                return billable.calculateFare(days);
            }
        }
        throw new BookingException("Vehicle not found: " + vehicleId);
    }
}