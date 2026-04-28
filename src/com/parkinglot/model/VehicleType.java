package com.parkinglot.model;

public enum VehicleType {
    BIKE(1),
    CAR(2),
    TRUCK(4);

    private final int size;

    VehicleType(int size) {
        this.size = size;
    }

    public int getSize() {
        return size;
    }
}
