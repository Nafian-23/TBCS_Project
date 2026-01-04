package service;

import model.*;
import xml.XMLData;
import java.util.*;

public class DeliveryService {
    private XMLData xmlData;
    private List<Driver> drivers;

    public DeliveryService() {
        this.xmlData = new XMLData();
        this.drivers = new ArrayList<>();
    }

    public void assignDelivery(String orderId, boolean isPriority) throws Exception {
        // Load drivers from XML
        drivers = xmlData.getAllDrivers();

        Driver assignedDriver = null;

        if (isPriority) {
            // Priority order - assign within 10 minutes
            System.out.println("Looking for available driver for PRIORITY order...");
            assignedDriver = findAvailableDriver("Car");
            if (assignedDriver != null) {
                System.out.println("Priority order assigned to driver: " + assignedDriver.getName());
                System.out.println("Vehicle: " + assignedDriver.getVehicleType());
            }
        } else {
            // Normal order - assign based on availability
            assignedDriver = findAvailableDriver(null);
            if (assignedDriver != null) {
                System.out.println("Order assigned to driver: " + assignedDriver.getName());
            }
        }

        if (assignedDriver != null) {
            xmlData.updateOrderStatus(orderId, "DELIVERING");
            assignedDriver.setAvailable(false);
        } else {
            System.out.println("No available drivers at the moment.");
        }
    }

    private Driver findAvailableDriver(String preferredVehicle) {
        for (Driver driver : drivers) {
            if (driver.isAvailable()) {
                if (preferredVehicle == null ||
                        driver.getVehicleType().equalsIgnoreCase(preferredVehicle)) {
                    return driver;
                }
            }
        }
        return null;
    }

    public boolean driverCheckout(String orderId, String driverId, String licenseNumber)
            throws Exception {
        // Verify driver and license
        for (Driver driver : drivers) {
            if (driver.getDriverId().equals(driverId) &&
                    driver.getLicenseNumber().equals(licenseNumber)) {

                System.out.println("Driver checkout successful!");
                System.out.println("Driver: " + driver.getName());
                System.out.println("License verified: " + licenseNumber);
                System.out.println("Order " + orderId + " handed over to driver.");

                return true;
            }
        }
        System.out.println("Driver verification failed!");
        return false;
    }

    public void markDelivered(String orderId) throws Exception {
        xmlData.updateOrderStatus(orderId, "DELIVERED");
        System.out.println("Order " + orderId + " marked as DELIVERED.");
    }
}