# Facade

> **In one line:** one simple door to many complicated parts.

## Real-life story
Press "Movie Mode." The projector, sound, and player all start. You do not press ten buttons.

## The problem
This is your controller without a facade:

```java
// OrderControllerWithoutFacade.java
public class OrderControllerWithoutFacade {
    public void placeOrder(String productId, double amount) {

        InventoryService inventory = new InventoryService();
        PaymentService payment = new PaymentService();
        ShippingService shipping = new ShippingService();
        NotificationService notification = new NotificationService();

        if (!inventory.checkStock(productId)) {
            return;
        }

        if (!payment.processPayment(amount)) {
            return;
        }

        shipping.createShipment(productId);

        notification.sendNotification("Order placed successfully");
    }
}
```

It knows four services and their order. If a mobile app needs the same steps, the code is copied.

## The fix
Put the steps in `OrderFacade`. The controller makes one call.

## Code
```java
// OrderFacade.java
public class OrderFacade {
    private InventoryService inventoryService;
    private PaymentService paymentService;
    private ShippingService shippingService;
    private NotificationService notificationService;

    public OrderFacade() {
        this.inventoryService = new InventoryService();
        this.paymentService = new PaymentService();
        this.shippingService = new ShippingService();
        this.notificationService = new NotificationService();
    }

    public void placeOrder(String productId, double amount) {
        if (!inventoryService.checkStock(productId)) {
            return;
        }

        if (!paymentService.processPayment(amount)) {
            return;
        }

        shippingService.createShipment(productId);

        notificationService.sendNotification("Order placed successfully");
    }
}

// OrderControllerWithFacade.java
public class OrderControllerWithFacade {
    private OrderFacade orderFacade;

    public OrderControllerWithFacade() {
        this.orderFacade = new OrderFacade();
    }

    public void placeOrder(String productId, double amount) {
        orderFacade.placeOrder(productId, amount);
    }
}

// Main.java
public class Main {
    public static void main(String[] args) {
        OrderControllerWithoutFacade orderController = new OrderControllerWithoutFacade();
        orderController.placeOrder("product123", 100.0);

        OrderControllerWithFacade orderControllerWithFacade = new OrderControllerWithFacade();
        orderControllerWithFacade.placeOrder("product456", 200.0);
    }
}
```
Run it from the repo root:
```bash
javac -d /tmp/dp Structural/Facade/OrderProcessingSystem/*.java && java -cp /tmp/dp Main
```
Output:
```text
Checking inventory...
Processing payment...
Creating shipment...
Order placed successfully
Checking inventory...
Processing payment...
Creating shipment...
Order placed successfully
```

The steps print twice because `Main` tries both controllers.

## Second example: home theater
```java
// HomeTheaterFacade.java
class HomeTheaterFacade {
    private final Projector projector;
    private final SoundSystem sound;
    private final StreamingBox player;

    public HomeTheaterFacade(Projector projector, SoundSystem sound, StreamingBox player) {
        this.projector = projector;
        this.sound = sound;
        this.player = player;
    }

    public void watchMovie(String movieTitle) {
        System.out.println("--- Starting Movie Mode ---");
        projector.turnOn();
        projector.setInput("HDMI 1");
        sound.turnOn();
        sound.setVolume(15);
        player.turnOn();
        player.playMovie(movieTitle);
        System.out.println("--- Enjoy your movie! ---\n");
    }
}

// Main.java
public class Main {
    public static void main(String[] args) {
        Projector projector = new Projector();
        SoundSystem sound = new SoundSystem();
        StreamingBox player = new StreamingBox();

        HomeTheaterFacade homeTheater = new HomeTheaterFacade(projector, sound, player);
        homeTheater.watchMovie("Inception");
    }
}
```
Run it from the repo root:
```bash
javac -sourcepath . -d /tmp/dp Structural/Facade/HomeTheatre/*.java && java -cp /tmp/dp Structural.Facade.HomeTheatre.Main
```
Output:
```text
--- Starting Movie Mode ---
Projector: Turning on...
Projector: Input set to HDMI 1
Sound System: Turning on...
Sound System: Volume set to 15
Streaming Box: Turning on...
Streaming Box: Playing 'Inception'
--- Enjoy your movie! ---
```

## In Java and Spring
- SLF4J is a simple logging front for several logging tools.
- Spring's `JdbcTemplate` hides opening, closing, and error-handling code.
- A Spring `@Service` can be a facade over smaller services.

## When to use it
- **Use it** when callers repeat the same steps across many classes.
- **Avoid it** when it only passes one call to one class.

## Remember
- It **simplifies**. It does not lock the inner classes away.
- Watch for a "god class" that knows and does everything.
- `HomeTheaterFacade` receives its parts, which makes testing easier. `OrderFacade` creates its own; in Spring, pass them in.

## Interview questions
**Facade or Adapter?** Facade makes a system easier. Adapter makes a mismatched interface fit.

**Facade or Mediator?** Facade calls the parts; they do not know it. In Mediator, the parts know the mediator and talk through it.

**Is an API Gateway a Facade?** Yes, the idea is the same at system level: one entry point to many services.

**Which principle does it support?** The Law of Demeter: know only your close neighbors.
