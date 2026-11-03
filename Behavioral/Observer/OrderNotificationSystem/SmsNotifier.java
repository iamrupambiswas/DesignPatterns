package Behavioral.Observer.OrderNotificationSystem;

public class SmsNotifier implements OrderObserver {
    @Override
    public void notifyOrderPlaced(String orderId) {
        System.out.println("SmsNotifier: Order placed with ID: " + orderId);
    }
}
