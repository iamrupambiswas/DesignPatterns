package Structural.Bridge.RemoteAndDevice;

public class SmartRemote extends Remote {

    public SmartRemote(Device device) {
        super(device);
    }

    @Override
    public void use() {
        System.out.println("Using smart remote!");
        device.turnOn();
        device.openApp("YouTube");
    }
}
