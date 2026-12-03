package Behavioral.State.OrderTracking;

public class PlacedState implements OrderState {

    @Override
    public void next(Order order) {
        System.out.println("Placed -> Shipped");
        order.setState(new ShippedState());
    }

    @Override
    public void cancel(Order order) {
        System.out.println("Placed -> Cancelled, money refunded");
        order.setState(new CancelledState());
    }
}
