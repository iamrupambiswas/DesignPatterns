package Structural.Bridge.RemoteAndDevice;

public class BasicRemote extends Remote {

    public BasicRemote(Device device) {
        super(device);
    }

    @Override
    public void use() {
        System.out.println("Using basic remote!");
        device.turnOn();
    }
}
