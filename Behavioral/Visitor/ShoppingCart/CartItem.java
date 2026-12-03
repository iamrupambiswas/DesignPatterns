package Behavioral.Visitor.ShoppingCart;

public interface CartItem {
    void accept(CartVisitor visitor);
}
