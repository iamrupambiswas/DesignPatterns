package Behavioral.Visitor.ShoppingCart;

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
