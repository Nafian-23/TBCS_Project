package service;

import model.*;
import xml.XMLData;
import java.util.*;

public class KitchenService {
    private XMLData xmlData;
    private List<Chef> chefs;

    public KitchenService() {
        this.xmlData = new XMLData();
        this.chefs = new ArrayList<>();
        initializeChefs();
    }

    private void initializeChefs() {
        chefs.add(new Chef("CHEF001", "Rahim", "Main Course"));
        chefs.add(new Chef("CHEF002", "Karim", "Desserts"));
        chefs.add(new Chef("CHEF003", "Salam", "Appetizers"));
    }

    public void prepareOrder(String orderId, boolean isPriority) throws Exception {
        // Mark order as preparing
        xmlData.updateOrderStatus(orderId, "PREPARING");

        // Assign chef
        Chef availableChef = findAvailableChef();
        if (availableChef != null) {
            availableChef.setAvailable(false);
            // Update order with chef assignment
            System.out.println("Order " + orderId + " assigned to Chef: " + availableChef.getName());

            // Estimate preparation time
            int prepTime = isPriority ? 15 : 30; // Priority orders faster
            System.out.println("Estimated preparation time: " + prepTime + " minutes");

            // Simulate preparation
            Thread.sleep(2000); // Simulate time passing
            xmlData.updateOrderStatus(orderId, "READY");
            availableChef.setAvailable(true);

            System.out.println("Order " + orderId + " is READY for delivery!");
        }
    }

    private Chef findAvailableChef() {
        for (Chef chef : chefs) {
            if (chef.isAvailable()) {
                return chef;
            }
        }
        return null;
    }
}