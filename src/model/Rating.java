package model;

import java.util.Date;

public class Rating {
    private String ratingId;
    private String orderId;
    private String customerId;
    private int stars; // 1-5
    private String comments;
    private Date ratingDate;

    public Rating(String ratingId, String orderId, String customerId, int stars) {
        this.ratingId = ratingId;
        this.orderId = orderId;
        this.customerId = customerId;
        this.stars = stars;
        this.ratingDate = new Date();
    }

    // Getters
    public String getRatingId() { return ratingId; }
    public String getOrderId() { return orderId; }
    public String getCustomerId() { return customerId; }
    public int getStars() { return stars; }
    public String getComments() { return comments; }
    public void setComments(String comments) { this.comments = comments; }
}