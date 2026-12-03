package parkinglot;

public class ParkingSpot {
    private final String spotId;
    private final SpotType spotType;
    private Vehicle parkedVehicle;

    public ParkingSpot(String spotId, SpotType spotType) {
        this.spotId = spotId;
        this.spotType = spotType;
    }

    public synchronized boolean isAvailable() {
        return parkedVehicle == null;
    }

    public synchronized boolean canFit(Vehicle vehicle) {
        return isAvailable() && spotType.canFit(vehicle.getType());
    }

    public synchronized boolean park(Vehicle vehicle) {
        if (!canFit(vehicle)) return false;
        parkedVehicle = vehicle;
        return true;
    }

    public synchronized Vehicle removeVehicle() {
        Vehicle removed = parkedVehicle;
        parkedVehicle = null;
        return removed;
    }

    public String getSpotId() { return spotId; }
    public SpotType getSpotType() { return spotType; }
    public synchronized Vehicle getParkedVehicle() { return parkedVehicle; }
}
