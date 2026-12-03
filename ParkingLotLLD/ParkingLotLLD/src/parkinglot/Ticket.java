package parkinglot;

import java.time.LocalDateTime;
import java.util.UUID;

public class Ticket {
    private final String ticketId;
    private final Vehicle vehicle;
    private final int floorNumber;
    private final String spotId;
    private final LocalDateTime entryTime;
    private LocalDateTime exitTime;
    private double amountPaid;

    public Ticket(Vehicle vehicle, int floorNumber, String spotId) {
        this.ticketId = UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        this.vehicle = vehicle;
        this.floorNumber = floorNumber;
        this.spotId = spotId;
        this.entryTime = LocalDateTime.now();
    }

    public String getTicketId() { return ticketId; }
    public Vehicle getVehicle() { return vehicle; }
    public int getFloorNumber() { return floorNumber; }
    public String getSpotId() { return spotId; }
    public LocalDateTime getEntryTime() { return entryTime; }
    public LocalDateTime getExitTime() { return exitTime; }
    public double getAmountPaid() { return amountPaid; }

    public void close(double amountPaid) {
        this.exitTime = LocalDateTime.now();
        this.amountPaid = amountPaid;
    }

    @Override
    public String toString() {
        return "Ticket ID: " + ticketId
                + "\nVehicle: " + vehicle
                + "\nFloor: " + floorNumber
                + "\nSpot: " + spotId
                + "\nEntry time: " + entryTime;
    }
}
