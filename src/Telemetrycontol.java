import java.util.List;
import java.util.Map;
public class Telemetrycontol {

    private final fleetfunc fleetSystem;

    public Telemetrycontol(fleetfunc fleetSystem) {
        this.fleetSystem = fleetSystem;
    }

    // Record new telemetry for a vehicle
    public void recordTelemetry(String vin, Telemetry data) {
        if (fleetSystem.getVehiclesMap().containsKey(vin)) {
            fleetSystem.rTelemetry(vin, data);
            System.out.println("Telemetry recorded for VIN: " + vin);
        } else {
            System.out.println("Vehicle with VIN " + vin + " not found.");
        }
    }

    // Get full telemetry history for a vehicle
    public List<Telemetry> getTelemetryHistory(String vin) {
        return fleetSystem.getTelemetryHistory().getOrDefault(vin, List.of());
    }

    // Get latest telemetry for a vehicle
    public Telemetry getLatestTelemetry(String vin) {
        return fleetSystem.getLatestTelemetry().get(vin);
    }

    // Get all system alerts
    public List<Alert> getAllAlerts() {
        return fleetSystem.getAllAlerts();
    }

    // Get telemetry history map (all vehicles)
    public Map<String, List<Telemetry>> getFullTelemetryData() {
        return fleetSystem.getTelemetryHistory();
    }
}

