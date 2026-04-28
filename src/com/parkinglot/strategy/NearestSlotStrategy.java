package com.parkinglot.strategy;

import com.parkinglot.model.ParkingFloor;
import com.parkinglot.model.ParkingSlot;
import java.util.List;

public class NearestSlotStrategy implements ParkingStrategy {

    @Override
    public ParkingSlot findSlot(List<ParkingFloor> floors) {
        for (ParkingFloor floor : floors) {
            ParkingSlot slot = floor.getNearestAvailableSlot();
            if (slot != null) return slot;
        }
        return null;
    }
}
