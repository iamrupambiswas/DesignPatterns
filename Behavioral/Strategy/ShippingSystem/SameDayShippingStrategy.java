package Behavioral.Strategy.ShippingSystem;

public class SameDayShippingStrategy implements ShippingStrategy {
    @Override
    public void shipPackage(String packageId) {
        System.out.println("Shipping package " + packageId + " with same-day shipping.");
    }
    
}
