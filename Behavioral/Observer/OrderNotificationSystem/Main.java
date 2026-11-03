package Behavioral.Observer.OrderNotificationSystem;

public class Main {
    public static void main(String[] args) {
        OrderService orderService = new OrderService();

        // Create observers
        OrderObserver emailNotifier = new EmailNotifier();
        OrderObserver smsNotifier = new SmsNotifier();
        OrderObserver inventoryService = new InventoryService();

        // Register observers
        orderService.registerObserver(emailNotifier);
        orderService.registerObserver(smsNotifier);
        orderService.registerObserver(inventoryService);

        // Place an order
        orderService.placeOrder("12345");
    }
}
