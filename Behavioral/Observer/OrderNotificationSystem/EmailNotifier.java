package Behavioral.Observer.OrderNotificationSystem;

public class EmailNotifier implements OrderObserver {
    @Override
    public void notifyOrderPlaced(String orderId) {
        System.out.println("EmailNotifier: Order placed with ID: " + orderId);
    }
    
}
