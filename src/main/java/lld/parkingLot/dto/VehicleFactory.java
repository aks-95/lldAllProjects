package lld.parkingLot.dto;

public class VehicleFactory {
    int id;
   public Vehicle getVehicle(String vehicleType, String numberPlate){
        return switch (vehicleType) {
            case "car" -> new Car(numberPlate);
            case "bus" -> new Bus(numberPlate);
            case "motorcycle" -> new MotorCycle(numberPlate);
            default -> throw new RuntimeException(vehicleType + " is not configured in system");
        };
    }
    
}
