import java.time.LocalDateTime;
import java.util.*;

public class data {

    public static Map<String, vehicles> getSampleVehicles() {
        Map<String, vehicles> vehicleMap = new HashMap<>();

        vehicles v1 = new vehicles("VIN001", "Toyota", "Camry", "FLEET-A", "Alice", "Active");
        vehicles v2 = new vehicles("VIN002", "Tesla", "Model 3", "FLEET-A", "Bob", "Active");

        vehicleMap.put(v1.getVin(), v1);
        vehicleMap.put(v2.getVin(), v2);

        return vehicleMap;
    }

    public static Map<String, List<Telemetry>> getSampleTelemetryHistory() {
        Map<String, List<Telemetry>> telemetryMap = new HashMap<>();

        List<Telemetry> telemetryVIN001 = Arrays.asList(
                new Telemetry(12.9716, 77.5946, 80, "ON", 60, 10000, Arrays.asList("P0010"), LocalDateTime.now().minusHours(10)),
                new Telemetry(12.9720, 77.5950, 85, "ON", 55, 10020, Arrays.asList(), LocalDateTime.now().minusHours(5)),
                new Telemetry(12.9725, 77.5960, 105, "ON", 10, 10050, Arrays.asList("P0420"), LocalDateTime.now().minusMinutes(30))
        );

        List<Telemetry> telemetryVIN002 = Arrays.asList(
                new Telemetry(28.6139, 77.2090, 70, "ON", 90, 5000, Arrays.asList(), LocalDateTime.now().minusHours(8)),
                new Telemetry(28.6142, 77.2100, 75, "ON", 85, 5025, Arrays.asList("P0300"), LocalDateTime.now().minusHours(3)),
                new Telemetry(28.6145, 77.2110, 95, "ON", 80, 5050, Arrays.asList(), LocalDateTime.now().minusMinutes(20))
        );

        telemetryMap.put("VIN001", telemetryVIN001);
        telemetryMap.put("VIN002", telemetryVIN002);

        return telemetryMap;
    }
}
