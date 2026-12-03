package Behavioral.Visitor.ShoppingCart;

public interface CartVisitor {
    void visit(Book book);
    void visit(Phone phone);
}
