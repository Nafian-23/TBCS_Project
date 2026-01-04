package service;

import model.*;
import xml.XMLData;
import java.util.*;

public class OrderService {
    private XMLData xmlData;
    private Map<String, Customer> customers;
    private Map<String, MenuItem> menu;

    public OrderService() {
        this.xmlData = new XMLData();
        this.customers = new HashMap<>();
        this.menu = new HashMap<>();
        initializeMenu();
    }

    private void initializeMenu() {
        menu.put("PIZZA001", new MenuItem("PIZZA001", "Margherita Pizza", "Pizza", 850));
        menu.put("BURGER001", new MenuItem("BURGER001", "Chicken Burger", "Burger", 350));
        menu.put("PASTA001", new MenuItem("PASTA001", "Spaghetti Carbonara", "Pasta", 550));
        menu.put("SALAD001", new MenuItem("SALAD001", "Caesar Salad", "Salad", 300));
    }

    public Order placeOrder(String customerId, List<String> itemIds) throws Exception {
        // Get or create customer
        Customer customer = customers.get(customerId);
        if (customer == null) {
            customer = xmlData.getCustomer(customerId);
            if (customer == null) {
                // New customer
                customer = new Customer(customerId, "Guest_" + customerId, "N/A", false);
            }
            customers.put(customerId, customer);
        }

        // Create order
        String orderId = "ORD" + System.currentTimeMillis();
        Order order = new Order(orderId, customerId);

        // Add items
        for (String itemId : itemIds) {
            MenuItem item = menu.get(itemId);
            if (item != null) {
                order.addItem(item);
            }
        }

        // Set queue number
        int queueNum = xmlData.getNextQueueNumber();
        order.setQueueNumber(queueNum);

        // Apply discount for registered customers
        if (customer.isRegistered()) {
            double discount = customer.calculateDiscount();
            // Logic to apply discount would go here
        }

        // Save to XML
        xmlData.saveOrder(order);

        // Update customer's order count
        customer.incrementOrders();
        xmlData.saveCustomer(customer);

        System.out.println("Order placed successfully!");
        System.out.println("Order ID: " + orderId);
        System.out.println("Queue Number: " + queueNum);
        System.out.println("Total: " + order.getTotalAmount() + " BDT");

        return order;
    }
}