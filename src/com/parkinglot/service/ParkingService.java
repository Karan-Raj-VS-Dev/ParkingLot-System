package com.parkinglot.service;

import com.parkinglot.factory.VehicleFactory;
import com.parkinglot.model.ParkingTicket;
import com.parkinglot.model.Vehicle;
import com.parkinglot.model.VehicleType;
import com.parkinglot.singleton.ParkingLot;
import com.parkinglot.strategy.NearestSlotStrategy;

public class ParkingService {

    private final ParkingLot parkingLot;

    public ParkingService() {
        this.parkingLot = ParkingLot.getInstance();
    }

    public void setupParkingLot(int numberOfFloors, int slotsPerFloor) {
        parkingLot.initialize(numberOfFloors, slotsPerFloor, new NearestSlotStrategy());
    }

    public ParkingTicket assignVehicle(VehicleType type, String licenseNumber) {
        Vehicle vehicle = VehicleFactory.createVehicle(type, licenseNumber.toUpperCase());
        return parkingLot.parkVehicle(vehicle);
    }

    public ParkingTicket findVehicle(String licenseNumber) {
        return parkingLot.findVehicle(licenseNumber.toUpperCase());
    }

    public int getAvailableSlots() { return parkingLot.getTotalAvailableSlots(); }
    public int getTotalCapacity() { return parkingLot.getTotalCapacity(); }
}
