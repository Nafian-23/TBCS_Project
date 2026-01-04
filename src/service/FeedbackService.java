package service;

import model.*;
import xml.XMLData;

public class FeedbackService {
    private XMLData xmlData;

    public FeedbackService() {
        this.xmlData = new XMLData();
    }

    public void submitRating(String orderId, String customerId, int stars, String comments)
            throws Exception {
        if (stars < 1 || stars > 5) {
            System.out.println("Rating must be between 1-5 stars");
            return;
        }

        String ratingId = "RAT" + System.currentTimeMillis();
        Rating rating = new Rating(ratingId, orderId, customerId, stars);

        if (comments != null && !comments.isEmpty()) {
            rating.setComments(comments);
        }

        xmlData.saveRating(rating);

        System.out.println("Thank you for your feedback!");
        System.out.println("Rating: " + stars + " stars");
        if (comments != null && !comments.isEmpty()) {
            System.out.println("Comments: " + comments);
        }
    }
}