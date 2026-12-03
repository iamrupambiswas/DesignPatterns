package Structural.Bridge.RemoteAndDevice;

public class SamsungTv implements Device {

    @Override
    public void turnOn() {
        System.out.println("Samsung TV: turned on");
    }

    @Override
    public void openApp(String app) {
        System.out.println("Samsung TV: opening " + app);
    }
}
