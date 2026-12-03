package Structural.Bridge.RemoteAndDevice;

public class SonyTv implements Device {

    @Override
    public void turnOn() {
        System.out.println("Sony TV: turned on");
    }

    @Override
    public void openApp(String app) {
        System.out.println("Sony TV: opening " + app);
    }
}
