package com.parkinglot.model;

public class ParkingSlot {
    private final int slotId;
    private final int slotNumber;
    private boolean isOccupied;
    private Vehicle vehicle;

    public ParkingSlot(int slotId, int slotNumber) {
        this.slotId = slotId;
        this.slotNumber = slotNumber;
        this.isOccupied = false;
        this.vehicle = null;
    }

    public int getSlotId() { return slotId; }
    public int getSlotNumber() { return slotNumber; }
    public boolean isOccupied() { return isOccupied; }
    public Vehicle getVehicle() { return vehicle; }

    public void assignVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
        this.isOccupied = true;
    }

    public void removeVehicle() {
        this.vehicle = null;
        this.isOccupied = false;
    }
}
