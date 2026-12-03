# State

> **In one line:** an object behaves differently as its state changes.

## Real-life story
You can cancel an online order before it ships. After it ships, the same Cancel button says no.

## The problem
```java
void cancel() {
    if (status.equals("PLACED")) { /* refund */ }
    else if (status.equals("SHIPPED")) { /* refuse */ }
    else if (status.equals("DELIVERED")) { /* refuse */ }
}
```
Every method repeats this long check.

## The fix
Each state is a class and knows what may happen next.

```text
Placed -> Shipped -> Delivered
   |
   +----> Cancelled
```

## Code
```java
// OrderState.java
public interface OrderState {
    void next(Order order);
    void cancel(Order order);
}

// Order.java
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

// PlacedState.java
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

// ShippedState.java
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

// DeliveredState.java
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

// CancelledState.java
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

// Main.java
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
```
Run it from the repo root:
```bash
javac -sourcepath . -d /tmp/dp Behavioral/State/OrderTracking/*.java && java -cp /tmp/dp Behavioral.State.OrderTracking.Main
```
Output:
```text
Placed -> Shipped
Cannot cancel, already shipped
Shipped -> Delivered
Placed -> Cancelled, money refunded
Order is cancelled, nothing to do
```

## In Java and Spring
- Java: `Thread` has states such as `NEW`, `RUNNABLE`, and `TERMINATED`. This is the idea, but not a class per state.
- Spring Statemachine is a project for describing states and moves between them.

## When to use it
- **Use it** for orders, ATMs, vending machines, or document approval.
- **Avoid it** for two simple states. A boolean or enum is easier.

## Remember
- Draw states and arrows before writing code.
- Make illegal moves fail clearly.
- These states have no fields, so one object of each could be shared.

## Interview questions
**State or Strategy?** State changes itself through an object's life; states may know the next one. Strategy is usually chosen by the caller.

**Who changes the state?** Either the state, as here, or the context (`Order`). Having the state do it keeps each rule close to its state.

**Could an enum do this?** Yes, if the rules are small. Use classes when each state has a lot of behavior.

**Popular practice problem?** Vending machine, ATM, traffic light, or elevator.
