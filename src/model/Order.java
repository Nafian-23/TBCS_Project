package model;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Order {
    private String orderId;
    private String customerId;
    private Date orderDate;
    private List<MenuItem> items;
    private double totalAmount;
    private String status; // PENDING, PREPARING, READY, DELIVERING, DELIVERED
    private int queueNumber;
    private boolean isPriority;
    private String assignedChefId;
    private String assignedDriverId;
    private int estimatedPrepTime; // in minutes

    public Order(String orderId, String customerId) {
        this.orderId = orderId;
        this.customerId = customerId;
        this.orderDate = new Date();
        this.items = new ArrayList<>();
        this.status = "PENDING";
        this.isPriority = false;
    }

    // Getters and setters
    public String getOrderId() { return orderId; }
    public String getCustomerId() { return customerId; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public int getQueueNumber() { return queueNumber; }
    public void setQueueNumber(int queueNumber) { this.queueNumber = queueNumber; }
    public boolean isPriority() { return isPriority; }
    public void setPriority(boolean priority) { isPriority = priority; }
    public String getAssignedChefId() { return assignedChefId; }
    public void setAssignedChefId(String chefId) { this.assignedChefId = chefId; }
    public String getAssignedDriverId() { return assignedDriverId; }
    public void setAssignedDriverId(String driverId) { this.assignedDriverId = driverId; }
    public int getEstimatedPrepTime() { return estimatedPrepTime; }
    public void setEstimatedPrepTime(int time) { this.estimatedPrepTime = time; }

    public void addItem(MenuItem item) {
        items.add(item);
        totalAmount += item.getPrice();
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public List<MenuItem> getItems() {
        return items;
    }
}