import java.time.LocalDateTime;
import java.util.List;

public class Telemetry {

        private double latitude;
        private double longitude;
        private double speed;
        private String engineStatus;
        private double fuel;
        private double odometer;
        private List<String> diagnosticCodes;
        private LocalDateTime timestamp;

        // Constructor
        public Telemetry(double latitude, double longitude, double speed, String engineStatus,
                             double fuel, double odometer, List<String> diagnosticCodes,
                             LocalDateTime timestamp) {
            this.latitude = latitude;
            this.longitude = longitude;
            this.speed = speed;
            this.engineStatus = engineStatus;
            this.fuel = fuel;
            this.odometer = odometer;
            this.diagnosticCodes = diagnosticCodes;
            this.timestamp = timestamp;
        }
        public double getLat() {
            return latitude;
        }

        public double getLong() {
            return longitude;
        }

        public double getSpeed() {
            return speed;
        }

        public String getEngineStatus() {
            return engineStatus;
        }

        public double getfuel() {
            return fuel;
        }

        public double getOdometerKm() {
            return odometer;
        }

        public List<String> getDiagnosticCodes() {
            return diagnosticCodes;
        }

        public LocalDateTime getTimestamp() {
            return timestamp;
        }
    }
