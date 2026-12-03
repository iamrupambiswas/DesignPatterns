package Behavioral.State.OrderTracking;

public class Main {
    public static void main(String[] args) {
        Order first = new Order();
        first.next();
        first.cancel();
        first.next();

        Order second = new Order();
        second.cancel();
        second.next();
    }
}
