package Behavioral.Observer.OrderNotificationSystem;

import java.util.*;

public class OrderService {
    List<OrderObserver> observers = new ArrayList<>();

    void registerObserver(OrderObserver observer) {
        observers.add(observer);
    }

    void removeObserver(OrderObserver observer) {
        observers.remove(observer);
    }

    void notifyObservers(String orderId) {
        for (OrderObserver observer : observers) {
            observer.notifyOrderPlaced(orderId);
        }
    }

    public void placeOrder(String orderId) {
        System.out.println("OrderService: Placing order with ID: " + orderId);
        notifyObservers(orderId);
    }
}
