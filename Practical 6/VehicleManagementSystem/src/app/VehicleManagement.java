package app;

import vehicles.*;

public class VehicleManagement {

    public static void main(String[] args) {

        Vehicle[] vehicles = {
            new Car("MH12AB1234", "Toyota", 1500000, 4),
            new Bike("MH14XY5678", "Honda", 90000, true),
            new Truck("MH15TR9999", "Tata", 2500000, 10)
        };

        System.out.println("===== VEHICLE MANAGEMENT SYSTEM =====");
        System.out.println();

        for (Vehicle vehicle : vehicles) {
            vehicle.displayDetails();
            System.out.println();
        }
    }
}