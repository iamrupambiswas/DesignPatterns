package Behavioral.Strategy.ShippingSystem;

public class ExpressShippingStrategy implements ShippingStrategy {
    @Override
    public void shipPackage(String packageId) {
        System.out.println("Shipping package " + packageId + " with express shipping.");
    }
}
