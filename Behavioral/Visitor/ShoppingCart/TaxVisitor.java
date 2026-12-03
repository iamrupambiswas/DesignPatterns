package Behavioral.Visitor.ShoppingCart;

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
