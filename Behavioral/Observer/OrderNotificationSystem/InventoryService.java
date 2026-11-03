package Behavioral.Observer.OrderNotificationSystem;

public class InventoryService implements OrderObserver {
    @Override
    public void notifyOrderPlaced(String orderId) {
        System.out.println("InventoryService: Order placed with ID: " + orderId);
    }
}
