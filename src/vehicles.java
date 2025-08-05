public class vehicles {

    private String v_id;
    private String manufacturer;
    private String model;
    private String fleetId;
    private String owner;
    private String registrationStatus;

    // Constructor
    public vehicles(String v_id, String manufacturer, String model, String fleetId,
                   String owner, String registrationStatus) {
        this.v_id = v_id;
        this.manufacturer = manufacturer;
        this.model = model;
        this.fleetId = fleetId;
        this.owner = owner;
        this.registrationStatus = registrationStatus;
    }

    // Getters
    public String getVin() {
        return v_id;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public String getModel() {
        return model;
    }

    public String getFleetId() {
        return fleetId;
    }

    public String getOwner() {
        return owner;
    }

    public String getRegistrationStatus() {
        return registrationStatus;
    }
    @Override
    public String toString() {
        return "VIN: " + v_id + " Manufacturer: " + manufacturer +" Model: " +  model + " FleetID: " + fleetId + " owner: " + owner + " registeration_status: " + registrationStatus;
    }



}
