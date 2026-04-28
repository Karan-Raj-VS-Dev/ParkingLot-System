package com.parkinglot.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ParkingTicket {
    private final String ticketId;
    private final Vehicle vehicle;
    private final int slotId;
    private final int floorNumber;
    private final LocalDateTime entryTime;

    public ParkingTicket(Vehicle vehicle, int slotId, int floorNumber) {
        this.ticketId = "TKT-" + System.currentTimeMillis();
        this.vehicle = vehicle;
        this.slotId = slotId;
        this.floorNumber = floorNumber;
        this.entryTime = LocalDateTime.now();
    }

    public String getTicketId() { return ticketId; }
    public Vehicle getVehicle() { return vehicle; }
    public int getSlotId() { return slotId; }
    public int getFloorNumber() { return floorNumber; }
    public LocalDateTime getEntryTime() { return entryTime; }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return "\n========== PARKING TICKET ==========\n" +
                "Ticket ID    : " + ticketId + "\n" +
                "Vehicle      : " + vehicle + "\n" +
                "Floor Number : " + floorNumber + "\n" +
                "Slot ID      : " + slotId + "\n" +
                "Entry Time   : " + entryTime.format(formatter) + "\n" +
                "====================================";
    }
}
