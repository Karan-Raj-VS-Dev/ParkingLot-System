package com.parkinglot;

import com.parkinglot.exception.SlotNotAvailableException;
import com.parkinglot.exception.VehicleNotFoundException;
import com.parkinglot.model.ParkingTicket;
import com.parkinglot.model.VehicleType;
import com.parkinglot.service.ParkingService;

import java.util.Scanner;

public class Main {

    private static final ParkingService parkingService = new ParkingService();
    private static final Scanner scanner = new Scanner(System.in);
    private static boolean isInitialized = false;

    public static void main(String[] args) {
        printWelcomeBanner();

        while (true) {
            printMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    setupParkingLot();
                    break;
                case "2":
                    if (!isInitialized) {
                        System.out.println("\n[!] Please setup the parking lot first (Option 1).");
                        break;
                    }
                    assignVehicle();
                    break;
                case "3":
                    if (!isInitialized) {
                        System.out.println("\n[!] Please setup the parking lot first (Option 1).");
                        break;
                    }
                    findVehicle();
                    break;
                case "4":
                    System.out.println("\n========================================");
                    System.out.println("  Thank you for using Parking System!");
                    System.out.println("========================================");
                    scanner.close();
                    return;
                default:
                    System.out.println("\n[!] Invalid choice. Please enter 1, 2, 3, or 4.");
            }
        }
    }

    private static void printWelcomeBanner() {
        System.out.println("\n=========================================");
        System.out.println("  MULTI-LEVEL PARKING LOT SYSTEM");
        System.out.println("=========================================");
    }

    private static void printMenu() {
        System.out.println("\n----------- MAIN MENU -----------");
        System.out.println("1. Setup Parking Lot (Floors & Slots)");
        System.out.println("2. Assign Vehicle to a Slot");
        System.out.println("3. Find Vehicle");
        System.out.println("4. Stop / Exit");
        if (isInitialized) {
            System.out.println("[Status] Available: " + parkingService.getAvailableSlots() +
                    " / " + parkingService.getTotalCapacity());
        }
        System.out.print("Enter your choice: ");
    }

    private static void setupParkingLot() {
        try {
            System.out.print("\nEnter number of floors: ");
            int floors = Integer.parseInt(scanner.nextLine().trim());
            if (floors <= 0) { System.out.println("[!] Number of floors must be positive."); return; }

            System.out.print("Enter number of slots per floor: ");
            int slots = Integer.parseInt(scanner.nextLine().trim());
            if (slots <= 0) { System.out.println("[!] Number of slots must be positive."); return; }
            if (slots > 99) { System.out.println("[!] Slots per floor cannot exceed 99 (slot ID format limit)."); return; }

            parkingService.setupParkingLot(floors, slots);
            isInitialized = true;

            System.out.println("\nSlot ID Format Examples:");
            System.out.println("  Floor 1, Slot 1 -> 101");
            System.out.println("  Floor 1, Slot 2 -> 102");
            if (floors >= 2) System.out.println("  Floor 2, Slot 1 -> 201");
        } catch (NumberFormatException e) {
            System.out.println("[!] Invalid number entered. Please try again.");
        }
    }

    private static void assignVehicle() {
        try {
            if (parkingService.getAvailableSlots() == 0) {
                System.out.println("\n[X] NO AVAILABILITY! All slots are currently occupied.");
                return;
            }

            System.out.println("\nSelect Vehicle Type:");
            System.out.println("1. CAR");
            System.out.println("2. BIKE");
            System.out.println("3. TRUCK");
            System.out.print("Enter choice: ");
            String typeChoice = scanner.nextLine().trim();

            VehicleType type;
            switch (typeChoice) {
                case "1": type = VehicleType.CAR; break;
                case "2": type = VehicleType.BIKE; break;
                case "3": type = VehicleType.TRUCK; break;
                default: System.out.println("[!] Invalid vehicle type."); return;
            }

            System.out.print("Enter Vehicle License Number: ");
            String licenseNumber = scanner.nextLine().trim();
            if (licenseNumber.isEmpty()) { System.out.println("[!] License number cannot be empty."); return; }

            ParkingTicket ticket = parkingService.assignVehicle(type, licenseNumber);
            System.out.println("\n[OK] Vehicle parked successfully!");
            System.out.println(ticket);

        } catch (SlotNotAvailableException e) {
            System.out.println("\n[X] " + e.getMessage());
        } catch (Exception e) {
            System.out.println("\n[!] Error: " + e.getMessage());
        }
    }

    private static void findVehicle() {
        try {
            System.out.print("\nEnter Vehicle License Number to find: ");
            String licenseNumber = scanner.nextLine().trim();
            if (licenseNumber.isEmpty()) { System.out.println("[!] License number cannot be empty."); return; }

            ParkingTicket ticket = parkingService.findVehicle(licenseNumber);
            System.out.println("\n[OK] Vehicle Found!");
            System.out.println(ticket);

        } catch (VehicleNotFoundException e) {
            System.out.println("\n[X] " + e.getMessage());
        } catch (Exception e) {
            System.out.println("\n[!] Error: " + e.getMessage());
        }
    }
}
