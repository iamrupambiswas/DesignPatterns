# Decorator

> **In one line:** add features by wrapping an object, without changing its class.

## Real-life story
Start with coffee. Add milk, then sugar. Each adds to the cost, and it is still a beverage.

## The problem
```text
Coffee, MilkCoffee, SugarCoffee, MilkSugarCoffee ...
```
With 5 extras there are 2^5 = 32 combinations. One class per combination is too many.

## The fix
| Role | In your code |
|---|---|
| Interface | `Beverage` |
| Original | `Coffee` |
| Base wrapper | `BeverageDecorator` |
| Features | `MilkDecorator`, `SugarDecorator` |

A wrapper **is** a `Beverage` and **has** a `Beverage`.

## Code
```java
// Beverage.java
public interface Beverage {
    double cost();
    String description();
}

// Coffee.java
public class Coffee implements Beverage {
    @Override
    public double cost() {
        return 100;
    }

    @Override
    public String description() {
        return "Coffee";
    }
}

// BeverageDecorator.java
abstract class BeverageDecorator implements Beverage {
    protected Beverage beverage;

    public BeverageDecorator(Beverage beverage) {
        this.beverage = beverage;
    }
}

// MilkDecorator.java
public class MilkDecorator extends BeverageDecorator {
    
    public MilkDecorator(Beverage beverage) {
        super(beverage);
    }

    @Override
    public double cost() {
        return beverage.cost() + 20;
    }

    @Override
    public String description() {
        return beverage.description() + " with Milk";
    }
}

// SugarDecorator.java
public class SugarDecorator extends BeverageDecorator {
    
    public SugarDecorator(Beverage beverage) {
        super(beverage);
    }

    @Override
    public double cost() {
        return beverage.cost() + 10;
    }

    @Override
    public String description() {
        return beverage.description() + " with Sugar";
    }
    
}

// Main.java
public class Main {
    public static void main(String[] args) {
        Beverage coffee = new Coffee();
        coffee = new MilkDecorator(coffee);
        coffee = new SugarDecorator(coffee);
        
        System.out.println(coffee.description() + " costs $" + coffee.cost());
    }
}
```
Run it from the repo root:
```bash
javac -sourcepath . -d /tmp/dp Structural/Decorator/Coffee/*.java && java -cp /tmp/dp Structural.Decorator.Coffee.Main
```
Output:
```text
Coffee with Milk with Sugar costs $130.0
```

Cost: 100 + 20 + 10 = 130.

## Second example: notifications
Email is wrapped with WhatsApp and SMS, so one `send()` sends all three.

```java
// WhatsappDecorator.java
public class WhatsappDecorator extends NotificationDecorator {
    
    public WhatsappDecorator(Notification notification) {
        super(notification);
    }

    @Override
    public void send() {
        notification.send();
        System.out.println("Sending WhatsApp notification");
    }
}

// Main.java
public class Main {
    public static void main(String[] args) {
        Notification emailNotification = new Email();
        emailNotification = new WhatsappDecorator(emailNotification);
        emailNotification = new SmsDecorator(emailNotification);

        emailNotification.send();
    }
}
```
Run it from the repo root:
```bash
javac -sourcepath . -d /tmp/dp Structural/Decorator/NotificationSystem/*.java && java -cp /tmp/dp Structural.Decorator.NotificationSystem.Main
```
Output:
```text
Sending email notification
Sending WhatsApp notification
Sending SMS notification
```

## In Java and Spring
- Java: `new BufferedReader(new FileReader("a.txt"))` adds buffering.
- Java: `Collections.unmodifiableList(list)` adds protection.
- Spring/Servlet: `HttpServletRequestWrapper` can add to a request.

## When to use it
- **Use it** for optional features that can be mixed.
- **Avoid it** when there is one fixed combination, or the order becomes confusing.

## Remember
- Same interface in, same interface out.
- Usually call the wrapped object, then add your part.
- Order can matter: compressing then encrypting is not the same as the reverse.

## Interview questions
**Decorator or inheritance?** Inheritance is fixed when you write the class. Decorators can be mixed at runtime.

**Decorator or Proxy?** Decorator **adds features**. Proxy **controls access**.

**Give a Java example.** The `java.io` stream and reader wrappers.

**What is a weakness?** Many small wrappers can be hard to debug, and `==` sees the wrapper, not the original.
