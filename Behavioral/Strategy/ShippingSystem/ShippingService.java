package Behavioral.Strategy.ShippingSystem;

public class ShippingService {
    private ShippingStrategy shippingStrategy;

    public ShippingService(ShippingStrategy shippingStrategy) {
        this.shippingStrategy = shippingStrategy;
    }

    public void shipPackage(String packageId) {
        shippingStrategy.shipPackage(packageId);
    }
}
