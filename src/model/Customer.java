package model;

public class Customer {
    private String customerId;
    private String name;
    private String phone;
    private boolean isRegistered;
    private int ordersThisMonth;

    public Customer(String customerId, String name, String phone, boolean isRegistered) {
        this.customerId = customerId;
        this.name = name;
        this.phone = phone;
        this.isRegistered = isRegistered;
        this.ordersThisMonth = 0;
    }

    // Getters and setters
    public String getCustomerId() { return customerId; }
    public String getName() { return name; }
    public int getOrdersThisMonth() { return ordersThisMonth; }
    public boolean isRegistered() { return isRegistered; }

    public void incrementOrders() { ordersThisMonth++; }
    public void resetMonthlyOrders() { ordersThisMonth = 0; }

    public double calculateDiscount() {
        if (!isRegistered) return 0.0;
        if (ordersThisMonth >= 10) return 0.15;  // 15% discount
        if (ordersThisMonth >= 5) return 0.10;   // 10% discount
        if (ordersThisMonth >= 3) return 0.05;   // 5% discount
        return 0.0;
    }
}