package Behavioral.Strategy.ShippingSystem;

public class Main {
    public static void main(String[] args) {
        ShippingService shippingService = new ShippingService(new ExpressShippingStrategy());
        shippingService.shipPackage("12345");
    }
}
