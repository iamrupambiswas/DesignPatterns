# Adapter

> **In one line:** make two things that do not fit work together.

## Real-life story
Your Indian charger does not fit a US socket. A travel adapter sits between them. Neither one changes.

## The problem
Your app calls `processPayment()`. The old service only has `makePayment()`.
```java
PaymentProcessor p = new OldPayService(); // does not compile
```
You may not be allowed to edit the old service.

## The fix
| Role | In your code |
|---|---|
| What the app wants (target) | `PaymentProcessor` |
| What you have (adaptee) | `OldPayService` |
| The translator (adapter) | `PaymentAdapter` |

## Code
```java
// PaymentProcessor.java
public interface PaymentProcessor {
    void processPayment(double amount);
}

// OldPayService.java
public class OldPayService {
    void makePayment(double amount) {
        System.out.println("Processing payment of $" + amount + " using OldPayService.");
    }
}

// PaymentAdapter.java
public class PaymentAdapter implements PaymentProcessor {
    private OldPayService oldPayService;

    public PaymentAdapter(OldPayService oldPayService) {
        this.oldPayService = oldPayService;
    }

    @Override
    public void processPayment(double amount) {
        oldPayService.makePayment(amount);
    }
}

// Main.java
public class Main {
    public static void main(String[] args) {
        OldPayService oldPayService = new OldPayService();
        PaymentProcessor paymentProcessor = new PaymentAdapter(oldPayService);
        paymentProcessor.processPayment(100.0);
    }
}
```
Run it from the repo root:
```bash
javac -d /tmp/dp Structural/Adapter/PaymentProcessor/*.java && java -cp /tmp/dp Main
```
Output:
```text
Processing payment of $100.0 using OldPayService.
```

## Second example: printer
`PrinterAdapter` lets a `LegacyPrinter` be used as a `Printer`. Here both methods are called `print()`, but the **types** still do not match.

```java
// PrinterAdapter.java
public class PrinterAdapter implements Printer{
    private LegacyPrinter legacyPrinter;

    public PrinterAdapter(LegacyPrinter legacyPrinter) {
        this.legacyPrinter = legacyPrinter;
    }

    @Override
    public void print() {
        legacyPrinter.print();
    }
}
```
Run it from the repo root:
```bash
javac -sourcepath . -d /tmp/dp Structural/Adapter/Printer/*.java && java -cp /tmp/dp Structural.Adapter.Printer.Main
```
Output:
```text
Printing using Legacy Printer...
```

## In Java and Spring
- Java: `InputStreamReader` turns a byte stream into a character reader.
- Spring MVC: `HandlerAdapter` lets Spring call many kinds of controllers in one way.

## When to use it
- **Use it** with old code or an outside library that you cannot change.
- **Avoid it** when you own both sides and can simply rename the method.

## Remember
- It **changes the interface**. It should not add business rules.
- It is usually added **after** the mismatch exists.
- Keep it thin: translate and pass the call on.

## Interview questions
**Object adapter or class adapter?** An object adapter holds the old object, as yours does. A class adapter inherits from it. Java prefers the first because a class can extend only one class.

**Adapter or Decorator?** Adapter changes the interface. Decorator keeps it and adds behavior.

**Adapter or Facade?** Adapter makes one thing fit an expected interface. Facade makes many things simpler.

**Where would you use it?** Around payment or SMS providers, so one can be replaced without changing the app.
