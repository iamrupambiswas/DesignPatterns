# Observer

> **In one line:** when one thing changes, everyone who signed up is told.

## Real-life story
You subscribe to a YouTube channel. A new video comes out, and every subscriber gets a message.

## The problem
```java
void placeOrder(String id) {
    email.send(id);
    sms.send(id);
    inventory.update(id); // every new reaction edits this class
}
```

## The fix
| Role | Order example | YouTube example |
|---|---|---|
| Sender (subject) | `OrderService` | `YoutubeChannel` |
| Listener interface | `OrderObserver` | `Subscriber` |
| Listeners | Email, SMS, Inventory | `User` |

## Code: order system
```java
// OrderObserver.java
public interface OrderObserver {
    void notifyOrderPlaced(String orderId);
}

// EmailNotifier.java
public class EmailNotifier implements OrderObserver {
    @Override
    public void notifyOrderPlaced(String orderId) {
        System.out.println("EmailNotifier: Order placed with ID: " + orderId);
    }
    
}

// OrderService.java
public class OrderService {
    List<OrderObserver> observers = new ArrayList<>();

    void registerObserver(OrderObserver observer) {
        observers.add(observer);
    }

    void removeObserver(OrderObserver observer) {
        observers.remove(observer);
    }

    void notifyObservers(String orderId) {
        for (OrderObserver observer : observers) {
            observer.notifyOrderPlaced(orderId);
        }
    }

    public void placeOrder(String orderId) {
        System.out.println("OrderService: Placing order with ID: " + orderId);
        notifyObservers(orderId);
    }
}

// Main.java
public class Main {
    public static void main(String[] args) {
        OrderService orderService = new OrderService();
        OrderObserver emailNotifier = new EmailNotifier();
        OrderObserver smsNotifier = new SmsNotifier();
        OrderObserver inventoryService = new InventoryService();
        orderService.registerObserver(emailNotifier);
        orderService.registerObserver(smsNotifier);
        orderService.registerObserver(inventoryService);
        orderService.placeOrder("12345");
    }
}
```
Run it from the repo root:
```bash
javac -sourcepath . -d /tmp/dp Behavioral/Observer/OrderNotificationSystem/*.java && java -cp /tmp/dp Behavioral.Observer.OrderNotificationSystem.Main
```
Output:
```text
OrderService: Placing order with ID: 12345
EmailNotifier: Order placed with ID: 12345
SmsNotifier: Order placed with ID: 12345
InventoryService: Order placed with ID: 12345
```

`SmsNotifier` and `InventoryService` look like `EmailNotifier`.

## Second example: YouTube
```java
// Subscriber.java
public interface Subscriber {
    void update(String message);
}

// YoutubeChannel.java
public class YoutubeChannel implements Channel {
    private List<Subscriber> subscribers = new ArrayList<>();
    private String latestVideo;

    @Override
    public void subscribe(Subscriber subscriber) {
        subscribers.add(subscriber);
    }

    @Override
    public void unsubscribe(Subscriber subscriber) {
        subscribers.remove(subscriber);
    }

    @Override
    public void notifySubscribers() {
        for (Subscriber subscriber : subscribers) {
            subscriber.update(latestVideo);
        }
    }

    public void uploadVideo(String videoTitle) {
        this.latestVideo = videoTitle;

        System.out.println(
            "\nNew video uploaded: " + videoTitle
        );

        notifySubscribers();
    }
    
}

// Main.java
public class Main {
    public static void main(String[] args) {
        YoutubeChannel channel = new YoutubeChannel();

        User user1 = new User("Alice");
        User user2 = new User("Bob");

        channel.subscribe(user1);
        channel.subscribe(user2);

        channel.uploadVideo("Design Patterns in Java");
    }
}
```
Run it from the repo root:
```bash
javac -d /tmp/dp Behavioral/Observer/YoutubeNotificationSystem/*.java && java -cp /tmp/dp Main
```
Output:
```text
New video uploaded: Design Patterns in Java
Alice received notification: Design Patterns in Java
Bob received notification: Design Patterns in Java
```

## In Java and Spring
- Java: Swing button listeners. The old `java.util.Observable` is deprecated.
- Spring: publish with `ApplicationEventPublisher`; listen with `@EventListener`.
```java
publisher.publishEvent(new OrderPlaced("12345"));

@EventListener
void sendEmail(OrderPlaced event) { /* ... */ }
```

## When to use it
- **Use it** when several parts react to one event.
- **Avoid it** when there is one fixed reaction. Call it directly.

## Remember
- Unsubscribe, or old listeners may never be removed from memory.
- In your code, calls happen one after another. A slow listener delays the rest; an exception stops them.
- Removing a listener while looping over an `ArrayList` can cause `ConcurrentModificationException`. `CopyOnWriteArrayList` can help.
- Spring listeners also run on the same thread unless made asynchronous.

## Interview questions
**Push or pull?** Push sends the data, as yours does. Pull sends a signal and the listener asks for data.

**Observer or Pub/Sub?** In Observer, the subject holds its listeners. In Pub/Sub, a broker such as Kafka sits between them.

**What if a listener fails?** Catch and log its error so the others continue, or use a reliable queue if the message must not be lost.

**Observer or Mediator?** Observer broadcasts an event. Mediator manages how several objects work together.
