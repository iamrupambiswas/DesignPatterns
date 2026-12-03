# Visitor

> **In one line:** add a new operation to a group of classes without editing them.

## Real-life story
A tax officer visits different shops. Each shop opens the door, and the officer uses the right rule.

## The problem
Each `Book` and `Phone` would need `getTax()`, `getShipping()`, `exportJson()`, and more. Their classes fill with unrelated work.

## The fix
| Role | In your code |
|---|---|
| Items | `Book`, `Phone` |
| Open the door | `accept(visitor)` |
| Visitor | `CartVisitor` |
| New operations | `TaxVisitor`, `ShippingVisitor` |

## Code
```java
// CartItem.java
public interface CartItem {
    void accept(CartVisitor visitor);
}

// Book.java
public class Book implements CartItem {

    final double price;

    public Book(double price) {
        this.price = price;
    }

    @Override
    public void accept(CartVisitor visitor) {
        visitor.visit(this);
    }
}

// Phone.java
public class Phone implements CartItem {

    final double price;

    public Phone(double price) {
        this.price = price;
    }

    @Override
    public void accept(CartVisitor visitor) {
        visitor.visit(this);
    }
}

// CartVisitor.java
public interface CartVisitor {
    void visit(Book book);
    void visit(Phone phone);
}

// TaxVisitor.java
public class TaxVisitor implements CartVisitor {

    private double total = 0;

    @Override
    public void visit(Book book) {
        // books are tax free in this example
    }

    @Override
    public void visit(Phone phone) {
        total += phone.price * 18 / 100;
    }

    public double getTotal() {
        return total;
    }
}

// ShippingVisitor.java
public class ShippingVisitor implements CartVisitor {

    private double total = 0;

    @Override
    public void visit(Book book) {
        total += 40;
    }

    @Override
    public void visit(Phone phone) {
        total += 100; // fragile
    }

    public double getTotal() {
        return total;
    }
}

// Main.java
public class Main {
    public static void main(String[] args) {
        List<CartItem> cart = List.of(new Book(500), new Phone(20000));

        TaxVisitor tax = new TaxVisitor();
        ShippingVisitor shipping = new ShippingVisitor();

        for (CartItem item : cart) {
            item.accept(tax);
            item.accept(shipping);
        }

        System.out.println("Tax: " + tax.getTotal());
        System.out.println("Shipping: " + shipping.getTotal());
    }
}
```
Run it from the repo root:
```bash
javac -sourcepath . -d /tmp/dp Behavioral/Visitor/ShoppingCart/*.java && java -cp /tmp/dp Behavioral.Visitor.ShoppingCart.Main
```
Output:
```text
Tax: 3600.0
Shipping: 140.0
```

Tax: 18% of 20,000 = 3,600. Shipping: 40 + 100 = 140. The tax rates are invented for this example.

## In Java and Spring
- Java: `Files.walkFileTree()` uses a `FileVisitor`.
- Spring: `BeanDefinitionVisitor` walks through bean definitions.

## When to use it
- **Use it** when item classes rarely change but operations grow often.
- **Avoid it** when you often add item types. Every visitor must change.

## Remember
- New **operation**: easy. New **item type**: hard.
- **Double dispatch:** the method chosen depends on both the item and the visitor.
- `visit(this)` must be written in every item, so Java knows its exact type.

## Interview questions
**What is double dispatch?** First `accept()` picks the item. Then `visit(this)` picks the right visitor method.

**Why not use `instanceof`?** You may forget a type. With Visitor, the compiler forces every visitor to handle it.

**Is there a newer choice in Java?** Yes. Java 21 sealed types and pattern-matching `switch` can check that every type is covered.
