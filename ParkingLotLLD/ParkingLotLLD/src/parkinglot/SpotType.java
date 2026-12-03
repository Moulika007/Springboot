package parkinglot;

public enum SpotType {
    BIKE, COMPACT, LARGE;

    public boolean canFit(VehicleType vehicleType) {
        return switch (this) {
            case BIKE -> vehicleType == VehicleType.BIKE;
            case COMPACT -> vehicleType == VehicleType.BIKE || vehicleType == VehicleType.CAR;
            case LARGE -> true;
        };
    }
}
