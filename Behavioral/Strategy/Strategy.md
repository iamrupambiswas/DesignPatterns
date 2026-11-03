# Strategy Pattern

## Problem
You need to support **multiple interchangeable algorithms/behaviors** for the same task — e.g. calculating shipping cost differently for `Standard`, `Express`, or `International` orders — and the choice should be easy to switch, extend, and test independently.

## Naive Solution
```java
public class ShippingCalculator {

    public double calculate(String type, double weight) {
        if (type.equals("STANDARD")) {
            return weight * 1.5;
        } else if (type.equals("EXPRESS")) {
            return weight * 3.0 + 5;
        } else if (type.equals("INTERNATIONAL")) {
            return weight * 5.0 + 20;
        }
        throw new IllegalArgumentException("Unknown type");
    }
}
```

## Why It Becomes Problematic
- Every new shipping type means **editing this method again**, growing the if/else chain forever — violates the Open/Closed Principle.
- All algorithms are crammed into **one class**, making it harder to test each in isolation (you're always testing through the branching logic).
- Can't swap the algorithm at **runtime** cleanly, or configure it externally, without passing strings around and hoping they match.
- Mixing multiple unrelated algorithms in one method makes the class harder to read as more branches pile up — a "switch statement smell."

## Pattern
**Strategy**: define a family of algorithms, encapsulate each one in its own class implementing a common interface, and make them interchangeable — the client picks (or is given) a strategy at runtime, and calls it through the shared interface without knowing which concrete algorithm is running.

Key ideas:
- Define a `Strategy` interface with one method representing "the algorithm."
- Each concrete strategy implements that interface with its own logic.
- The context class (or client) holds a reference to a `Strategy` and delegates to it — swapping strategies just means swapping the reference.

## Java Implementation
```java
// Strategy interface
public interface ShippingStrategy {
    double calculate(double weight);
}

// Concrete strategies
public class StandardShipping implements ShippingStrategy {
    public double calculate(double weight) {
        return weight * 1.5;
    }
}

public class ExpressShipping implements ShippingStrategy {
    public double calculate(double weight) {
        return weight * 3.0 + 5;
    }
}

public class InternationalShipping implements ShippingStrategy {
    public double calculate(double weight) {
        return weight * 5.0 + 20;
    }
}
```

```java
// Context — delegates to whichever strategy it's given
public class ShippingCalculator {
    private final ShippingStrategy strategy;

    public ShippingCalculator(ShippingStrategy strategy) {
        this.strategy = strategy;
    }

    public double calculate(double weight) {
        return strategy.calculate(weight); // no idea which concrete strategy this is
    }
}
```

Usage:
```java
ShippingCalculator calculator = new ShippingCalculator(new ExpressShipping());
double cost = calculator.calculate(4.0); // 3.0*4 + 5 = 17.0

// Swap the algorithm entirely by swapping the strategy — no branching logic touched
ShippingCalculator intlCalculator = new ShippingCalculator(new InternationalShipping());
```
Adding a new shipping type is just a new class implementing `ShippingStrategy` — zero changes to `ShippingCalculator` or any existing strategy.

## Real Spring Example
Spring Security's `PasswordEncoder` is a textbook Strategy: the interface defines "encode/verify a password," and you can plug in `BCryptPasswordEncoder`, `Argon2PasswordEncoder`, or others interchangeably. A common application-level example — pluggable discount strategies:

```java
public interface DiscountStrategy {
    double applyDiscount(double price);
}

@Component("regularDiscount")
public class RegularDiscount implements DiscountStrategy {
    public double applyDiscount(double price) { return price; }
}

@Component("premiumDiscount")
public class PremiumDiscount implements DiscountStrategy {
    public double applyDiscount(double price) { return price * 0.9; }
}

@Component("blackFridayDiscount")
public class BlackFridayDiscount implements DiscountStrategy {
    public double applyDiscount(double price) { return price * 0.5; }
}
```
```java
@Service
public class PricingService {

    private final Map<String, DiscountStrategy> strategies;

    // Spring injects ALL DiscountStrategy beans, keyed by bean name
    public PricingService(Map<String, DiscountStrategy> strategies) {
        this.strategies = strategies;
    }

    public double getPrice(double basePrice, String customerTier) {
        DiscountStrategy strategy = strategies.getOrDefault(customerTier + "Discount", strategies.get("regularDiscount"));
        return strategy.applyDiscount(basePrice);
    }
}
```
```java
double finalPrice = pricingService.getPrice(100.0, "premium"); // 90.0
```
Same Strategy idea as the Factory example earlier, but the emphasis here is different: Factory is about **which object to create**; Strategy is about **which algorithm/behavior to run** — often the two combine naturally, as they do here, where Spring's DI picks the right strategy at runtime with zero if/else chains.

## When NOT to Use It
- When there's really only **one algorithm**, and no realistic need for alternatives — the interface + concrete class ceremony is unnecessary indirection.
- When the "algorithms" are trivially simple (a one-line difference) — a simple parameter or enum-based switch may be clearer than a full class hierarchy.
- When strategies need to share a lot of **common state or helper logic** — if every concrete strategy ends up duplicating the same setup code, consider a Template Method (shared skeleton with overridable steps) instead.
- When the choice of strategy **never actually changes at runtime** and is effectively fixed at compile time — hardcoding the one behavior directly may be simpler than the indirection Strategy introduces.