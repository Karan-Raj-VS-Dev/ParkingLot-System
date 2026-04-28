package com.parkinglot.model;

import java.util.ArrayList;
import java.util.List;

public class ParkingFloor {
    private final int floorNumber;
    private final List<ParkingSlot> slots;

    public ParkingFloor(int floorNumber, int numberOfSlots) {
        this.floorNumber = floorNumber;
        this.slots = new ArrayList<>();
        initializeSlots(numberOfSlots);
    }

    private void initializeSlots(int numberOfSlots) {
        for (int i = 1; i <= numberOfSlots; i++) {
            int slotId = (floorNumber * 100) + i;
            slots.add(new ParkingSlot(slotId, i));
        }
    }

    public int getFloorNumber() { return floorNumber; }
    public List<ParkingSlot> getSlots() { return slots; }

    public ParkingSlot getNearestAvailableSlot() {
        for (ParkingSlot slot : slots) {
            if (!slot.isOccupied()) return slot;
        }
        return null;
    }

    public int getAvailableSlotCount() {
        int count = 0;
        for (ParkingSlot slot : slots) {
            if (!slot.isOccupied()) count++;
        }
        return count;
    }

    public int getTotalSlots() { return slots.size(); }
}
