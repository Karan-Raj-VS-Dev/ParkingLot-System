package com.parkinglot.singleton;

import com.parkinglot.exception.SlotNotAvailableException;
import com.parkinglot.exception.VehicleNotFoundException;
import com.parkinglot.model.ParkingFloor;
import com.parkinglot.model.ParkingSlot;
import com.parkinglot.model.ParkingTicket;
import com.parkinglot.model.Vehicle;
import com.parkinglot.strategy.ParkingStrategy;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ParkingLot {

    private static ParkingLot instance;
    private final List<ParkingFloor> floors;
    private final Map<String, ParkingTicket> activeTickets;
    private ParkingStrategy parkingStrategy;

    private ParkingLot() {
        this.floors = new ArrayList<>();
        this.activeTickets = new HashMap<>();
    }

    public static ParkingLot getInstance() {
        if (instance == null) {
            synchronized (ParkingLot.class) {
                if (instance == null) {
                    instance = new ParkingLot();
                }
            }
        }
        return instance;
    }

    public void initialize(int numberOfFloors, int slotsPerFloor, ParkingStrategy strategy) {
        floors.clear();
        activeTickets.clear();
        for (int i = 1; i <= numberOfFloors; i++) {
            floors.add(new ParkingFloor(i, slotsPerFloor));
        }
        this.parkingStrategy = strategy;
        System.out.println("\n[OK] Parking Lot initialized with " + numberOfFloors +
                " floor(s) and " + slotsPerFloor + " slot(s) per floor.");
        System.out.println("[OK] Total capacity: " + (numberOfFloors * slotsPerFloor) + " vehicles.");
    }

    public ParkingTicket parkVehicle(Vehicle vehicle) {
        if (activeTickets.containsKey(vehicle.getLicenseNumber())) {
            throw new SlotNotAvailableException(
                    "Vehicle with license " + vehicle.getLicenseNumber() + " is already parked!");
        }

        ParkingSlot slot = parkingStrategy.findSlot(floors);
        if (slot == null) {
            throw new SlotNotAvailableException("No availability! All slots are occupied.");
        }

        slot.assignVehicle(vehicle);
        int floorNumber = slot.getSlotId() / 100;
        ParkingTicket ticket = new ParkingTicket(vehicle, slot.getSlotId(), floorNumber);
        activeTickets.put(vehicle.getLicenseNumber(), ticket);
        return ticket;
    }

    public ParkingTicket findVehicle(String licenseNumber) {
        ParkingTicket ticket = activeTickets.get(licenseNumber.toUpperCase());
        if (ticket == null) ticket = activeTickets.get(licenseNumber);
        if (ticket == null) {
            throw new VehicleNotFoundException(
                    "Vehicle with license number '" + licenseNumber + "' not found in parking lot.");
        }
        return ticket;
    }

    public List<ParkingFloor> getFloors() { return floors; }
    public Map<String, ParkingTicket> getActiveTickets() { return activeTickets; }

    public int getTotalAvailableSlots() {
        int count = 0;
        for (ParkingFloor floor : floors) count += floor.getAvailableSlotCount();
        return count;
    }

    public int getTotalCapacity() {
        int count = 0;
        for (ParkingFloor floor : floors) count += floor.getTotalSlots();
        return count;
    }
}
