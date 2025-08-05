import java.util.ArrayList;
import java.util.List;

public class VehicleControl {

    private final fleetfunc fleetSystem;

    public  VehicleControl(fleetfunc fleetSystem) {
        this.fleetSystem = fleetSystem;
    }

    // Create/Register a new vehicle
        public void createVehicle(vehicles vehicle) {
            fleetSystem.register(vehicle);
            System.out.println("Vehicle registered: " + vehicle.getVin());
        }
        // List all vehicles
        public List<vehicles> listVehicles() {
            return new ArrayList<>(fleetSystem.getVehiclesMap().values());
        }


    // Get specific vehicle by VIN
        public vehicles getVehicleByVin(String vin) {
            return fleetSystem.getVehiclesMap().get(vin);
        }


    // Delete a vehicle by VIN
        public void deleteVehicle(String vin) {
            if (fleetSystem.getVehiclesMap().remove(vin) != null) {
                System.out.println("Vehicle deleted: " + vin);
            } else {
                System.out.println("Vehicle not found for deletion: " + vin);
            }
        }
    }
