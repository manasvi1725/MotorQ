import java.util.Scanner;
import java.util.*;
public class Main {
    public static void main(String[] args) {
        Map<String, vehicles> vehicleMap = new HashMap<>();

        vehicles v1 = new vehicles("VIN123", "Tesla", "Model S", "2022", "fleet1", "active");
        vehicles v2 = new vehicles("VIN456", "Ford", "F-150", "2021", "fleet2","maintenance");

        vehicleMap.put(v1.getVin(), v1);
        vehicleMap.put(v2.getVin(), v2);
        fleetfunc fleetFunc = new fleetfunc(vehicleMap);
        VehicleControl vehiclectrl = new VehicleControl(fleetFunc);

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Vehicle Management ---");
            System.out.println("1. Register Vehicle");
            System.out.println("2. List Vehicles");
            System.out.println("3. Get Vehicle by VIN");
            System.out.println("4. Delete Vehicle");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    System.out.print("Enter VIN: ");
                    String vin = sc.nextLine();
                    System.out.print("Enter Model: ");
                    String model = sc.nextLine();
                    System.out.print("Enter Fleet ID: ");
                    String fleetId = sc.nextLine();
                    System.out.print("Enter registeration status");
                    String status = sc.nextLine();
                    System.out.print("Enter owner");
                    String owner = sc.nextLine();
                    System.out.print("Enter manufacturer");
                    String manufacturer = sc.nextLine();



                    vehicles v = new vehicles(vin, model, fleetId,owner, status, manufacturer);
                    vehiclectrl.createVehicle(v);
                    System.out.println("Vehicle Registered!");
                    break;

                case 2:
                    List<vehicles> vehicles = vehiclectrl.listVehicles();
                    if (vehicles.isEmpty()) {
                        System.out.println("No vehicles found.");
                    } else {
                        for (vehicles vehicle : vehicles) {
                            System.out.println(vehicle);
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter VIN: ");
                    String vin_id = sc.nextLine();
                    vehicles found = vehiclectrl.getVehicleByVin(vin_id);
                    if (found != null) {
                        System.out.println(found);
                    } else {
                        System.out.println("Vehicle not found.");
                    }
                    break;

                case 4:
                    System.out.print("Enter VIN to delete: ");
                    String vinDelete = sc.nextLine();
                    vehiclectrl.deleteVehicle(vinDelete);
                    System.out.println("Vehicle deleted (if VIN existed).");
                    break;

                case 5:
                    System.out.println("Exiting...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }

    }
}