package xml;

import model.*;
import java.util.*;

public class XMLData {
    private XMLHandler customerHandler;
    private XMLHandler orderHandler;
    private XMLHandler driverHandler;
    private XMLHandler ratingHandler;

    public XMLData() {
        customerHandler = new XMLHandler("data/customers.xml");
        orderHandler = new XMLHandler("data/orders.xml");
        driverHandler = new XMLHandler("data/drivers.xml");
        ratingHandler = new XMLHandler("data/ratings.xml");
    }

    // Customer operations
    public void saveCustomer(Customer customer) throws Exception {
        List<String[]> data = customerHandler.loadFromXML("customer");
        String[] record = {
                customer.getCustomerId(),
                customer.getName(),
                customer.isRegistered() ? "true" : "false",
                String.valueOf(customer.getOrdersThisMonth())
        };
        data.add(record);
        customerHandler.saveToXML(data, "customers",
                new String[]{"customer", "id", "name", "registered", "ordersThisMonth"});
    }

    public Customer getCustomer(String customerId) throws Exception {
        List<String[]> data = customerHandler.loadFromXML("customer");
        for (String[] record : data) {
            if (record[0].equals(customerId)) {
                return new Customer(record[0], record[1], "",
                        Boolean.parseBoolean(record[2]));
            }
        }
        return null;
    }

    // Order operations
    public void saveOrder(Order order) throws Exception {
        List<String[]> data = orderHandler.loadFromXML("order");
        String[] record = {
                order.getOrderId(),
                order.getCustomerId(),
                order.getStatus(),
                String.valueOf(order.getQueueNumber()),
                order.isPriority() ? "true" : "false",
                String.valueOf(order.getTotalAmount())
        };
        data.add(record);
        orderHandler.saveToXML(data, "orders",
                new String[]{"order", "id", "customerId", "status",
                        "queueNumber", "isPriority", "totalAmount"});
    }

    public void updateOrderStatus(String orderId, String status) throws Exception {
        orderHandler.updateElement(orderId, "order", status);
    }

    public int getNextQueueNumber() throws Exception {
        List<String[]> orders = orderHandler.loadFromXML("order");
        return orders.size() + 1;
    }

    // Driver operations
    public List<Driver> getAllDrivers() throws Exception {
        List<Driver> drivers = new ArrayList<>();
        List<String[]> data = driverHandler.loadFromXML("driver");
        for (String[] record : data) {
            drivers.add(new Driver(record[0], record[1], record[2], record[3]));
        }
        return drivers;
    }

    // Rating operations
    public void saveRating(Rating rating) throws Exception {
        List<String[]> data = ratingHandler.loadFromXML("rating");
        String[] record = {
                rating.getRatingId(),
                rating.getOrderId(),
                rating.getCustomerId(),
                String.valueOf(rating.getStars()),
                rating.getComments() != null ? rating.getComments() : ""
        };
        data.add(record);
        ratingHandler.saveToXML(data, "ratings",
                new String[]{"rating", "id", "orderId", "customerId", "stars", "comments"});
    }
}