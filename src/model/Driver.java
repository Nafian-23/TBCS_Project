package model;

public class Driver {
    private String driverId;
    private String name;
    private String licenseNumber;
    private String vehicleType;
    private boolean isAvailable;

    public Driver(String driverId, String name, String licenseNumber, String vehicleType) {
        this.driverId = driverId;
        this.name = name;
        this.licenseNumber = licenseNumber;
        this.vehicleType = vehicleType;
        this.isAvailable = true;
    }

    // Getters and setters
    public String getDriverId() { return driverId; }
    public String getName() { return name; }
    public String getLicenseNumber() { return licenseNumber; }
    public String getVehicleType() { return vehicleType; }
    public boolean isAvailable() { return isAvailable; }
    public void setAvailable(boolean available) { isAvailable = available; }
}