package parkinglot;

import java.time.Duration;
import java.time.LocalDateTime;

public class FeeCalculator {
    // Example hourly rates in INR. Any started hour is charged as a full hour.
    public double calculateFee(VehicleType type, LocalDateTime entry, LocalDateTime exit) {
        long minutes = Math.max(1, Duration.between(entry, exit).toMinutes());
        long hours = Math.max(1, (long) Math.ceil(minutes / 60.0));

        double hourlyRate = switch (type) {
            case BIKE -> 10.0;
            case CAR -> 20.0;
            case TRUCK -> 40.0;
        };
        return hours * hourlyRate;
    }
}
