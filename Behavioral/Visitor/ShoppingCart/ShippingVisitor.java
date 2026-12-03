package Behavioral.Visitor.ShoppingCart;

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
