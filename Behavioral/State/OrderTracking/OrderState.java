package Behavioral.State.OrderTracking;

public interface OrderState {
    void next(Order order);
    void cancel(Order order);
}
