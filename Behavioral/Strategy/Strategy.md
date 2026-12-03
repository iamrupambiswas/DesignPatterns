# Strategy

> **In one line:** put each way of doing a job in its own class, then swap them freely.

## Real-life story
At checkout you can pay by card, PayPal, or UPI. The shop only needs to say "pay."

## The problem
```java
if (type.equals("CARD")) { /* card code */ }
else if (type.equals("PAYPAL")) { /* PayPal code */ }
else if (type.equals("UPI")) { /* UPI code */ }
```
Each new method makes this class longer. A mistake in one can break the others.

## The fix
| Role | In your code |
|---|---|
| Strategy | `PaymentStrategy` |
| Real strategies | Credit card, PayPal, UPI |
| User of the strategy (context) | `PaymentService` |

## Code
```java
// PaymentStrategy.java
public interface PaymentStrategy {
    void pay(int amount);
}

// CreditCardPaymentStrategy.java
public class CreditCardPaymentStrategy implements PaymentStrategy {
    @Override
    public void pay(int amount) {
        System.out.println("Paid " + amount + " using Credit Card.");
    }
}

// PaypalPaymentStrategy.java
public class PaypalPaymentStrategy implements PaymentStrategy {
    @Override
    public void pay(int amount) {
        System.out.println("Paid " + amount + " using PayPal.");
    }
}

// UpiPaymentStrategy.java
public class UpiPaymentStrategy implements PaymentStrategy {
    @Override
    public void pay(int amount) {
        System.out.println("Paid " + amount + " using UPI.");
    }
}

// PaymentService.java
public class PaymentService {
    PaymentStrategy paymentStrategy;

    public PaymentService(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }

    public void makePayment(int amount) {
        paymentStrategy.pay(amount);
    }
}

// Main.java
public class Main {
    public static void main(String[] args) {
        PaymentService paymentService = new PaymentService(new PaypalPaymentStrategy());
        paymentService.makePayment(100);
    }
}
```
Run it from the repo root:
```bash
javac -d /tmp/dp Behavioral/Strategy/PaymentSystem/*.java && java -cp /tmp/dp Main
```
Output:
```text
Paid 100 using PayPal.
```

To use UPI, pass `new UpiPaymentStrategy()`. `PaymentService` does not change.

## Second example: shipping
Standard, express, and same-day shipping are three strategies.

```java
// ShippingStrategy.java
public interface ShippingStrategy {
    void shipPackage(String packageId);
}

// ShippingService.java
public class ShippingService {
    private ShippingStrategy shippingStrategy;

    public ShippingService(ShippingStrategy shippingStrategy) {
        this.shippingStrategy = shippingStrategy;
    }

    public void shipPackage(String packageId) {
        shippingStrategy.shipPackage(packageId);
    }
}

// Main.java
public class Main {
    public static void main(String[] args) {
        ShippingService shippingService = new ShippingService(new ExpressShippingStrategy());
        shippingService.shipPackage("12345");
    }
}
```
Run it from the repo root:
```bash
javac -sourcepath . -d /tmp/dp Behavioral/Strategy/ShippingSystem/*.java && java -cp /tmp/dp Behavioral.Strategy.ShippingSystem.Main
```
Output:
```text
Shipping package 12345 with express shipping.
```

## In Java and Spring
- Java: pass a `Comparator` to `list.sort(...)` to choose how to sort.
- Spring Security: `PasswordEncoder` has several password-hashing choices.
- A short strategy can be a lambda:
```java
PaymentService cash = new PaymentService(amount -> System.out.println("Paid " + amount + " in cash."));
```

## When to use it
- **Use it** when there are several ways to do one job.
- **Avoid it** when there is only one way, or a tiny `if` is clear.

## Remember
- "Many ways to do the same thing" means Strategy.
- The caller normally chooses the strategy.
- Strategy uses composition: a class **has** a strategy.

## Interview questions
**Strategy or State?** Strategy is usually chosen from outside, and strategies do not know each other. State changes as the object moves through its life.

**Strategy or Template Method?** Strategy swaps a whole behavior with composition. Template Method changes some steps with inheritance.

**Does Strategy remove every `if`?** No. Something must still choose. Put that choice in one place, such as a factory or Spring map.

**Which principle does it show?** Open/Closed: add a class without editing the service.
