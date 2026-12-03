package Behavioral.State.OrderTracking;

public class ShippedState implements OrderState {

    @Override
    public void next(Order order) {
        System.out.println("Shipped -> Delivered");
        order.setState(new DeliveredState());
    }

    @Override
    public void cancel(Order order) {
        System.out.println("Cannot cancel, already shipped");
    }
}
