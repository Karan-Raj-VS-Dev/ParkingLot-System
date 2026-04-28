package com.parkinglot.strategy;

import com.parkinglot.model.ParkingFloor;
import com.parkinglot.model.ParkingSlot;
import java.util.List;

public interface ParkingStrategy {
    ParkingSlot findSlot(List<ParkingFloor> floors);
}
