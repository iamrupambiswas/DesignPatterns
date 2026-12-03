package Behavioral.Visitor.ShoppingCart;

import java.util.List;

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
