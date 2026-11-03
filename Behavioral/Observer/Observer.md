# Observer Pattern

## Problem
You need multiple parts of your system to **react when something happens** — e.g. when an `Order` is placed, you need to update inventory, send a confirmation email, and notify the shipping system — without the `Order` class having to know the details of every single thing that should happen afterward.

## Naive Solution
```java
public class OrderService {

    private final InventoryService inventoryService = new InventoryService();
    private final EmailService emailService = new EmailService();
    private final ShippingService shippingService = new ShippingService();

    public void placeOrder(Order order) {
        // ... core order logic ...

        inventoryService.updateStock(order);
        emailService.sendConfirmation(order);
        shippingService.scheduleDelivery(order);
    }
}
```

## Why It Becomes Problematic
- `OrderService` is **tightly coupled** to every interested party — adding a new reaction (e.g. "log to analytics") means editing `OrderService` directly, again and again.
- `OrderService` shouldn't need to know or care *who* is interested in "order placed" events — that's mixing core business logic with unrelated side-effect orchestration.
- Hard to add or remove reactions dynamically (e.g. per environment, per feature flag) without touching the core class.
- Testing `placeOrder()` drags in all its dependents' behavior, even when you only want to test the core order logic itself.

## Pattern
**Observer**: define a one-to-many dependency between objects, so that when one object (the **subject**) changes state or an event occurs, all its dependents (**observers**) are notified automatically — the subject doesn't need to know anything about them beyond a common interface.

Key ideas:
- The subject keeps a list of observers and exposes `subscribe()`/`unsubscribe()` methods.
- Observers implement a common interface with an `update()`/`onEvent()` method.
- When something happens, the subject loops through its observers and notifies each — completely decoupled from what each observer actually does.

## Java Implementation
```java
// Observer interface
public interface OrderObserver {
    void onOrderPlaced(Order order);
}

// Concrete observers
public class InventoryObserver implements OrderObserver {
    public void onOrderPlaced(Order order) {
        System.out.println("Updating stock for " + order.getProductId());
    }
}

public class EmailObserver implements OrderObserver {
    public void onOrderPlaced(Order order) {
        System.out.println("Sending confirmation email for order " + order.getId());
    }
}

public class ShippingObserver implements OrderObserver {
    public void onOrderPlaced(Order order) {
        System.out.println("Scheduling delivery for order " + order.getId());
    }
}
```

```java
// Subject — manages observers, has NO idea what they actually do
public class OrderService {
    private final List<OrderObserver> observers = new ArrayList<>();

    public void subscribe(OrderObserver observer) {
        observers.add(observer);
    }

    public void unsubscribe(OrderObserver observer) {
        observers.remove(observer);
    }

    public void placeOrder(Order order) {
        // ... core order logic ...

        for (OrderObserver observer : observers) {
            observer.onOrderPlaced(order); // notify everyone, generically
        }
    }
}
```

Usage:
```java
OrderService orderService = new OrderService();
orderService.subscribe(new InventoryObserver());
orderService.subscribe(new EmailObserver());
orderService.subscribe(new ShippingObserver());

orderService.placeOrder(new Order("order-1", "SKU-001"));
// All three observers react — OrderService never referenced their concrete classes
```
Adding an `AnalyticsObserver` later is just one new class + one `subscribe()` call — zero changes to `OrderService`.

## Real Spring Example
Spring has **first-class support for Observer** via its application event system — no manual observer list needed:

```java
// The "event" — equivalent to what the subject notifies about
public class OrderPlacedEvent {
    private final Order order;

    public OrderPlacedEvent(Order order) {
        this.order = order;
    }

    public Order getOrder() { return order; }
}
```
```java
@Service
public class OrderService {

    private final ApplicationEventPublisher eventPublisher; // Spring's built-in "subject"

    public OrderService(ApplicationEventPublisher eventPublisher) {
        this.eventPublisher = eventPublisher;
    }

    public void placeOrder(Order order) {
        // ... core order logic ...
        eventPublisher.publishEvent(new OrderPlacedEvent(order)); // notify, no idea who's listening
    }
}
```
```java
// Observers — just annotate a method, Spring wires up the subscription automatically
@Component
public class InventoryListener {
    @EventListener
    public void onOrderPlaced(OrderPlacedEvent event) {
        System.out.println("Updating stock for " + event.getOrder().getProductId());
    }
}

@Component
public class EmailListener {
    @EventListener
    public void onOrderPlaced(OrderPlacedEvent event) {
        System.out.println("Sending confirmation email for " + event.getOrder().getId());
    }
}
```
`OrderService` publishes an event and moves on — it has zero references to `InventoryListener` or `EmailListener`. Spring's `ApplicationEventPublisher` + `@EventListener` **is** the Observer pattern, built into the framework; you can even make listeners `@Async` or `@TransactionalEventListener(phase = AFTER_COMMIT)` for more control over when/how they fire.

## When NOT to Use It
- When there's only **one, tightly-coupled reaction** that will always happen together with the triggering action — a direct method call is simpler and easier to trace than an event/observer indirection.
- When the **order of execution matters strictly** and must be guaranteed — plain observer notification order isn't always obvious or guaranteed (especially with Spring's async/event listeners), so critical sequencing may need explicit orchestration instead.
- When debugging "what triggers what" becomes hard to follow — event-driven flows can obscure the call chain, making it harder to trace a bug back to its root cause compared to straightforward method calls.
- When observers need to **return a value or fail the operation itself** (e.g. validation that should block the action) — Observer is meant for one-way notification of "this happened," not for a synchronous request/response or approval flow.