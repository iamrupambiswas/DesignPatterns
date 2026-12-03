package Behavioral.State.OrderTracking;

public class DeliveredState implements OrderState {

    @Override
    public void next(Order order) {
        System.out.println("Already delivered");
    }

    @Override
    public void cancel(Order order) {
        System.out.println("Cannot cancel, already delivered");
    }
}
