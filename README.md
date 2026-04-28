# Multi-Level Parking Lot System

A console-based Java application that simulates a multi-level parking lot, built using core object-oriented principles and several classic design patterns. The system supports dynamic configuration of floors and slots, intelligent slot assignment, and quick vehicle lookup.

---

## Features

- **Dynamic Setup**: Configure number of floors and number of slots per floor at runtime.
- **Smart Slot Assignment**: Vehicles are automatically assigned to the nearest available slot (lowest floor, lowest slot number first).
- **Slot ID Format**: Slot IDs follow the convention `<FloorNumber><SlotNumber>` — e.g., `101` (Floor 1, Slot 1), `205` (Floor 2, Slot 5).
- **Find Vehicle**: Locate any parked vehicle by license number, returning its floor and slot info instantly.
- **Capacity Awareness**: Real-time tracking of available vs. occupied slots.
- **No Database**: Fully in-memory; the system starts fresh on every run.

---

## Design Patterns Used

| Pattern       | Where it's used                          | Why                                                                 |
|---------------|------------------------------------------|---------------------------------------------------------------------|
| **Singleton** | `ParkingLot.java`                        | There must be exactly one parking lot instance throughout the app. |
| **Factory**   | `VehicleFactory.java`                    | Centralized creation of `Car`, `Bike`, and `Truck` objects.        |
| **Strategy**  | `ParkingStrategy` + `NearestSlotStrategy`| Allows swapping the slot-assignment algorithm without changing the lot logic. |
| **Facade**    | `ParkingService.java`                    | Simplifies the API the UI uses by hiding lower-level details.      |

### Why these patterns?

- **Singleton** ensures the lot's state (slots, tickets) is consistent across the application — there's only ever one physical parking lot.
- **Factory** decouples vehicle creation from client code. Adding a new vehicle type later requires only one change.
- **Strategy** makes parking logic pluggable. Today it's "nearest slot"; tomorrow you could add "random", "by-vehicle-type-zone", or "load-balance-floors" with zero changes to existing code.
- **Facade** keeps `Main.java` free of inner workings — it talks to one clean service class.

---

## Project Structure

```
ParkingLotSystem/
├── README.md
└── src/
    └── com/
        └── parkinglot/
            ├── Main.java
            ├── model/
            │   ├── Vehicle.java
            │   ├── Car.java
            │   ├── Bike.java
            │   ├── Truck.java
            │   ├── VehicleType.java
            │   ├── ParkingSlot.java
            │   ├── ParkingFloor.java
            │   └── ParkingTicket.java
            ├── factory/
            │   └── VehicleFactory.java
            ├── strategy/
            │   ├── ParkingStrategy.java
            │   └── NearestSlotStrategy.java
            ├── singleton/
            │   └── ParkingLot.java
            ├── service/
            │   └── ParkingService.java
            └── exception/
                ├── SlotNotAvailableException.java
                └── VehicleNotFoundException.java
```

---

## How to Run

### Prerequisites
- **JDK 8 or higher** installed
- A terminal / command prompt

### Steps

1. **Navigate to the project directory:**
   ```bash
   cd "/Users/vkaran/Documents/My mini Projects/ParkingLotSystem"
   ```

2. **Compile all Java files:**
   ```bash
   javac -d out $(find src -name "*.java")
   ```

3. **Run the application:**
   ```bash
   java -cp out com.parkinglot.Main
   ```

### Alternative (using IntelliJ / Eclipse / VS Code)
- Open the `ParkingLotSystem` folder as a project.
- Mark `src` as the sources root.
- Run `Main.java`.

---

## Application Flow

```
----------- MAIN MENU -----------
1. Setup Parking Lot (Floors & Slots)
2. Assign Vehicle to a Slot
3. Find Vehicle
4. Stop / Exit
```

### 1. Setup Parking Lot
- Input: number of floors and slots per floor.
- The system generates slot IDs like `101, 102, ..., 201, 202, ...`.

### 2. Assign Vehicle
- Choose vehicle type (CAR / BIKE / TRUCK).
- Enter the license number.
- System finds the **nearest available slot** and issues a parking ticket with full details.
- If the lot is full, you'll see: `NO AVAILABILITY! All slots are currently occupied.`

### 3. Find Vehicle
- Enter the license number.
- System returns the original parking ticket (slot ID, floor, entry time).

### 4. Stop / Exit
- Cleanly shuts down the application.

---

## Design Highlights

- **Thread-safe Singleton** uses double-checked locking.
- **Exception-driven flow** for clean error handling (`SlotNotAvailableException`, `VehicleNotFoundException`).
- **License normalization** (case-insensitive) prevents duplicate parks for the same vehicle.
- **Extensibility**: Adding a new vehicle type or a new parking strategy each requires only one new class.

---

## Future Enhancements

- Pricing by duration / vehicle type
- Vehicle exit and ticket-close flow
- Per-vehicle-type slot zones (bike-only, truck-only)
- Persistence (file or database)
- REST API layer
- Multi-entry / multi-exit gate simulation
