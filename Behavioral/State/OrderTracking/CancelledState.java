package Behavioral.State.OrderTracking;

public class CancelledState implements OrderState {

    @Override
    public void next(Order order) {
        System.out.println("Order is cancelled, nothing to do");
    }

    @Override
    public void cancel(Order order) {
        System.out.println("Already cancelled");
    }
}
