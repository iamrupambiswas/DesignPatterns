package Behavioral.Strategy.ShippingSystem;

public class StandardShippingStrategy implements ShippingStrategy {
    @Override
    public void shipPackage(String packageId) {
        System.out.println("Shipping package " + packageId + " with standard shipping.");
    }
}
