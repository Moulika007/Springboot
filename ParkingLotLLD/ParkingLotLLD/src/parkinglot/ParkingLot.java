package parkinglot;

import java.time.LocalDateTime;
import java.util.*;

public class ParkingLot {
    private final String name;
    private final List<ParkingFloor> floors = new ArrayList<>();
    private final Map<String, Ticket> activeTickets = new HashMap<>();
    private final Map<String, ParkingSpot> occupiedSpots = new HashMap<>();
    private final FeeCalculator feeCalculator = new FeeCalculator();

    public ParkingLot(String name) {
        this.name = name;
    }

    public void addFloor(ParkingFloor floor) {
        floors.add(floor);
    }

    // Synchronized so two entry requests cannot allocate the same spot concurrently.
    public synchronized Ticket parkVehicle(Vehicle vehicle) {
        for (ParkingFloor floor : floors) {
            ParkingSpot spot = floor.findAvailableSpot(vehicle);
            if (spot != null && spot.park(vehicle)) {
                Ticket ticket = new Ticket(vehicle, floor.getFloorNumber(), spot.getSpotId());
                activeTickets.put(ticket.getTicketId(), ticket);
                occupiedSpots.put(ticket.getTicketId(), spot);
                return ticket;
            }
        }
        return null;
    }

    public synchronized Payment exitVehicle(String ticketId) {
        Ticket ticket = activeTickets.get(ticketId);
        if (ticket == null) {
            throw new IllegalArgumentException("Invalid or already-used ticket: " + ticketId);
        }

        LocalDateTime exitTime = LocalDateTime.now();
        double fee = feeCalculator.calculateFee(
                ticket.getVehicle().getType(), ticket.getEntryTime(), exitTime);

        Payment payment = new Payment(ticketId, fee);
        if (payment.isSuccessful()) {
            ParkingSpot spot = occupiedSpots.remove(ticketId);
            if (spot != null) spot.removeVehicle();
            ticket.close(fee);
            activeTickets.remove(ticketId);
        }
        return payment;
    }

    public synchronized int getAvailableSpotCount() {
        int count = 0;
        for (ParkingFloor floor : floors) count += floor.getAvailableSpotCount();
        return count;
    }

    public String getName() { return name; }
}
