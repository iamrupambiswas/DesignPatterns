package Behavioral.Visitor.ShoppingCart;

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
