import java.time.LocalDateTime;

import java.util.*;
import java.time.Duration;

public class fleetfunc {
    //store vehicle names
    private Map<String,vehicles>vehiclesmap = new HashMap<>();
    //store telemetry data for each vehicle
    private final Map<String, List<Telemetry>> telemetryHis = new HashMap<>();
    // for alerts
    private final List<Alert> alerts = new ArrayList<>();
    // was asked to get latest telemetry as well
    private final Map<String, Telemetry> latest = new HashMap<>();
    private final Map<String, LocalDateTime> lastSpeed = new HashMap<>();
    private final Map<String,LocalDateTime> lastfuel = new HashMap<>();

    private Map<String, Integer> speedViolations = new HashMap<>();
    private Map<String, Integer> fuelViolations = new HashMap<>();
    public fleetfunc(Map<String, vehicles> vehiclesmap) {
        this.vehiclesmap = vehiclesmap;
    }


    public void register(vehicles vehicle){
        vehiclesmap.put(vehicle.getVin(),vehicle);
    }


    public void rTelemetry(String vin, Telemetry data) {
        telemetryHis.computeIfAbsent(vin, k -> new ArrayList<>()).add(data);
        //add in latest and check for any alerts
        latest.put(vin,data);
        check(vin, data);
    }
    //alert function
    private void check(String vin, Telemetry data) {

        LocalDateTime now = data.getTimestamp();

        if (data.getSpeed() > 100) {
            int count = speedViolations.getOrDefault(vin, 0) + 1;
            speedViolations.put(vin, count);

            if (count >= 3) {
                LocalDateTime lastAlert = lastSpeed.get(vin);
                if (lastAlert == null || Duration.between(lastAlert, now).toMinutes() >= 2) {
                    alerts.add(new Alert(vin, "SpeedViolation", "High", "Speed exceeded 100 km/h for 3 consecutive readings"));
                    lastSpeed.put(vin, now);
                    speedViolations.put(vin, 0);
                }
            }
        } else {
            speedViolations.put(vin, 0);
        }


        if (data.getfuel() < 15) {
            int count = fuelViolations.getOrDefault(vin, 0) + 1;
            fuelViolations.put(vin, count);

            if (count >= 3) {
                LocalDateTime lastAlert = lastfuel.get(vin);
                if (lastAlert == null || Duration.between(lastAlert, now).toMinutes() >= 6) {
                    alerts.add(new Alert(vin, "LowFuel", "Medium", "Fuel/Battery below 15% for 3 consecutive readings"));
                    lastfuel.put(vin, now);
                    fuelViolations.put(vin, 0);
                }
            }
        } else {
            fuelViolations.put(vin, 0);
        }
    }


    public long activecnt() {
        long cnt =0;

        for(Map.Entry<String,Telemetry> entry: latest.entrySet()){
            Telemetry data = entry.getValue();
            LocalDateTime time = data.getTimestamp();
            LocalDateTime now = LocalDateTime.now();
            Duration range = Duration.between(time,now);

            long hours = range.toHours();
            if(hours<24){
                cnt++;
            }

        }
        return cnt;
    }
    public long inactivecnt(){
        return vehiclesmap.size() - activecnt();
    }

    public double avgfuelLevel(String fleetID){
        double total = 0.0;
        int cnt =0;
        for(vehicles vehicle : vehiclesmap.values()){
            if(vehicle.getFleetId().equals(fleetID)){
                String v_id = vehicle.getVin();
                Telemetry data = latest.get(v_id);

                if(data!=null){
                    total += data.getfuel();
                    cnt++;
                }
            }
        }
        if(cnt==0){
            return 0.0;
        }
        return total/cnt;
    }

    //total distance travelled

public double getTotalDistanceLast24Hours(String fleetId) {
    double dist = 0.0;
    LocalDateTime now = LocalDateTime.now();
    LocalDateTime cutoff = now.minusHours(24);

    for (vehicles vehicle : vehiclesmap.values()) {
        if (!vehicle.getFleetId().equals(fleetId)) continue;

        List<Telemetry> history = telemetryHis.getOrDefault(vehicle.getVin(), Collections.emptyList());

        double start = -1, end = -1;

        for (Telemetry data : history) {
            if (!data.getTimestamp().isBefore(cutoff)) {
                if (start == -1) {
                    start = data.getOdometerKm();
                }
                end = data.getOdometerKm();
            }
        }

        if (start != -1 && end > start) {
            dist += (end - start);
        }
    }

    return dist;
}
    // Additional helper getters for telemetry, alerts, vehicles if needed:
    public Map<String, vehicles> getVehiclesMap() {
        return vehiclesmap;
    }

    public Map<String, List<Telemetry>> getTelemetryHistory() {
        return telemetryHis;
    }

    public Map<String, Telemetry> getLatestTelemetry() {
        return latest;
    }

    public List<Alert> getAllAlerts() {
        return alerts;
    }









}
