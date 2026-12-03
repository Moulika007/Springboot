# Parking Lot LLD — Java

A console-based Low-Level Design implementation of a multi-floor parking lot.

## Requirements
- Java 17 or later (uses switch expressions)
- No external libraries

## Project structure

```text
ParkingLotLLD/
├── README.md
└── src/
    └── parkinglot/
        ├── Bike.java
        ├── Car.java
        ├── FeeCalculator.java
        ├── Main.java
        ├── ParkingFloor.java
        ├── ParkingLot.java
        ├── ParkingSpot.java
        ├── Payment.java
        ├── SpotType.java
        ├── Ticket.java
        ├── Truck.java
        ├── Vehicle.java
        └── VehicleType.java
```

## Compile and run

Open a terminal in the `ParkingLotLLD` folder and run:

### Windows PowerShell

```powershell
javac -d out src/parkinglot/*.java
java -cp out parkinglot.Main
```

### macOS / Linux

```bash
javac -d out src/parkinglot/*.java
java -cp out parkinglot.Main
```

## Implemented features
- Multiple parking floors and spot types
- Bike, car, and truck vehicle classes
- Vehicle-compatible spot allocation
- Entry ticket generation
- Exit processing and spot release
- Hourly fee calculation (started hour rounded up)
- Demo payment processing
- Synchronized entry/exit methods to protect allocation state

## Demo fee rates
- Bike: Rs. 10 per hour
- Car: Rs. 20 per hour
- Truck: Rs. 40 per hour

These are example rates and can be changed in `FeeCalculator.java`.

## Design notes
- `Vehicle` is an abstract base class; `Car`, `Bike`, and `Truck` inherit from it.
- `SpotType` determines which vehicle types can use each spot.
- `ParkingLot` coordinates floors, tickets, allocation, and exits.
- `FeeCalculator` keeps pricing logic separate from parking management.
- `Payment` is a demo object that assumes payment succeeds; connect a real payment gateway for production use.

This is an educational LLD example, not a production-ready parking system.
