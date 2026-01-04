import service.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        try {
            System.out.println("=== TasteBuds Catering System (TBCS) ===\n");

            // Initialize services
            OrderService orderService = new OrderService();
            KitchenService kitchenService = new KitchenService();
            DeliveryService deliveryService = new DeliveryService();
            FeedbackService feedbackService = new FeedbackService();

            Scanner scanner = new Scanner(System.in);

            // 1. PLACING AN ORDER
            System.out.println("1. PLACING AN ORDER");
            System.out.println("-------------------");

            System.out.print("Enter Customer ID: ");
            String customerId = scanner.nextLine();

            List<String> items = new ArrayList<>();
            System.out.println("Available Items:");
            System.out.println("1. PIZZA001 - Margherita Pizza (850 BDT)");
            System.out.println("2. BURGER001 - Chicken Burger (350 BDT)");
            System.out.println("3. PASTA001 - Spaghetti Carbonara (550 BDT)");
            System.out.println("Enter item codes (comma separated): ");
            String itemInput = scanner.nextLine();

            for (String item : itemInput.split(",")) {
                items.add(item.trim());
            }

            boolean isPriority = false;
            System.out.print("Is this a priority order? (yes/no): ");
            if (scanner.nextLine().equalsIgnoreCase("yes")) {
                isPriority = true;
            }

            // Place order
            var order = orderService.placeOrder(customerId, items);

            System.out.println("\nPress Enter to continue to kitchen preparation...");
            scanner.nextLine();

            // 2. KITCHEN PREPARATION
            System.out.println("\n2. KITCHEN PREPARATION (Head Chef)");
            System.out.println("-----------------------------------");
            kitchenService.prepareOrder(order.getOrderId(), isPriority);

            System.out.println("\nPress Enter to continue to delivery assignment...");
            scanner.nextLine();

            // 3. DELIVERY ASSIGNMENT
            System.out.println("\n3. DELIVERY ASSIGNMENT");
            System.out.println("----------------------");
            deliveryService.assignDelivery(order.getOrderId(), isPriority);

            System.out.println("\nPress Enter to continue to driver checkout...");
            scanner.nextLine();

            // 4. DRIVER CHECKOUT
            System.out.println("\n4. DRIVER CHECKOUT");
            System.out.println("------------------");
            System.out.print("Enter Driver ID: ");
            String driverId = scanner.nextLine();
            System.out.print("Enter License Number: ");
            String license = scanner.nextLine();

            boolean checkoutSuccess = deliveryService.driverCheckout(
                    order.getOrderId(), driverId, license);

            if (checkoutSuccess) {
                System.out.println("\nPress Enter to mark order as delivered...");
                scanner.nextLine();

                // Mark delivered
                deliveryService.markDelivered(order.getOrderId());

                System.out.println("\nPress Enter to collect customer feedback...");
                scanner.nextLine();

                // 5. CUSTOMER FEEDBACK
                System.out.println("\n5. CUSTOMER FEEDBACK");
                System.out.println("--------------------");
                System.out.print("Rate your order (1-5 stars): ");
                int rating = Integer.parseInt(scanner.nextLine());

                System.out.print("Any comments? (press Enter to skip): ");
                String comments = scanner.nextLine();

                feedbackService.submitRating(order.getOrderId(), customerId, rating, comments);
            }

            System.out.println("\n=== Order Process Complete ===");
            System.out.println("Order ID: " + order.getOrderId());
            System.out.println("Status: DELIVERED");
            System.out.println("Thank you for using TasteBuds!");

            scanner.close();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}