package Behavioral.State.OrderTracking;

public class Order {

    private OrderState state = new PlacedState();

    void setState(OrderState state) {
        this.state = state;
    }

    public void next() {
        state.next(this);
    }

    public void cancel() {
        state.cancel(this);
    }
}
