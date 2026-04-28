package com.parkinglot.factory;

import com.parkinglot.model.Bike;
import com.parkinglot.model.Car;
import com.parkinglot.model.Truck;
import com.parkinglot.model.Vehicle;
import com.parkinglot.model.VehicleType;

public class VehicleFactory {

    public static Vehicle createVehicle(VehicleType type, String licenseNumber) {
        if (licenseNumber == null || licenseNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("License number cannot be empty");
        }

        switch (type) {
            case CAR:   return new Car(licenseNumber);
            case BIKE:  return new Bike(licenseNumber);
            case TRUCK: return new Truck(licenseNumber);
            default:
                throw new IllegalArgumentException("Unsupported vehicle type: " + type);
        }
    }
}
