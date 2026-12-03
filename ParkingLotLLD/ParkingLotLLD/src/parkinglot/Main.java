package parkinglot;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        ParkingLot parkingLot = new ParkingLot("City Center Parking");

        ParkingFloor floor1 = new ParkingFloor(1);
        floor1.addSpot(new ParkingSpot("1-B1", SpotType.BIKE));
        floor1.addSpot(new ParkingSpot("1-C1", SpotType.COMPACT));
        floor1.addSpot(new ParkingSpot("1-L1", SpotType.LARGE));

        ParkingFloor floor2 = new ParkingFloor(2);
        floor2.addSpot(new ParkingSpot("2-B1", SpotType.BIKE));
        floor2.addSpot(new ParkingSpot("2-C1", SpotType.COMPACT));
        floor2.addSpot(new ParkingSpot("2-L1", SpotType.LARGE));

        parkingLot.addFloor(floor1);
        parkingLot.addFloor(floor2);

        System.out.println("=== " + parkingLot.getName() + " ===");
        System.out.println("Available spots: " + parkingLot.getAvailableSpotCount());

        Vehicle car = new Car("TN 37 AB 1234");
        Ticket ticket = parkingLot.parkVehicle(car);

        if (ticket == null) {
            System.out.println("Parking full: no suitable spot available.");
            return;
        }

        System.out.println("\n--- ENTRY TICKET ---");
        System.out.println(ticket);
        System.out.println("Available spots after entry: " + parkingLot.getAvailableSpotCount());

        // Small delay only to make the demo duration non-zero.
        Thread.sleep(1200);

        Payment payment = parkingLot.exitVehicle(ticket.getTicketId());

        System.out.println("\n--- EXIT / PAYMENT ---");
        System.out.println("Ticket ID: " + payment.getTicketId());
        System.out.printf("Amount paid: Rs. %.2f%n", payment.getAmount());
        System.out.println("Payment successful: " + payment.isSuccessful());
        System.out.println("Available spots after exit: " + parkingLot.getAvailableSpotCount());

        // Demonstrate different vehicle types.
        Ticket bikeTicket = parkingLot.parkVehicle(new Bike("TN 37 XY 5678"));
        System.out.println("\nBike parking: "
                + (bikeTicket == null ? "No suitable spot" : bikeTicket.getSpotId()));
    }
}
