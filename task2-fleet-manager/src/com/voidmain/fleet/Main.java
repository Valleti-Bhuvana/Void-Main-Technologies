package com.voidmain.fleet;

import com.voidmain.fleet.exception.BookingException;
import com.voidmain.fleet.model.Bike;
import com.voidmain.fleet.model.Car;
import com.voidmain.fleet.model.Vehicle;
import com.voidmain.fleet.service.FleetService;

public class Main {
    public static void main(String[] args) {
        FleetService service = new FleetService();
        service.addVehicle(new Car("C101", "Honda City", 45.0));
        service.addVehicle(new Bike("B201", "Royal Enfield", 20.0));

        System.out.println("--- Fleet Inventory ---");
        for (Vehicle v : service.getFleet()) {
            System.out.println(v);
        }

        try {
            double carFare = service.rentVehicle("C101", 3);
            System.out.printf("%nBooked C101 for 3 days. Total Fare: $%.2f%n", carFare);

            service.rentVehicle("C101", 2);
        } catch (BookingException | IllegalArgumentException ex) {
            System.out.println("Handled error: " + ex.getMessage());
        } finally {
            System.out.println("--- Booking attempt finished ---");
        }
    }
}