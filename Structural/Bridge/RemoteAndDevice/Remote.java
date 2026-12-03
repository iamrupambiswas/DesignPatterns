package Structural.Bridge.RemoteAndDevice;

public abstract class Remote {

    protected final Device device; // the bridge

    protected Remote(Device device) {
        this.device = device;
    }

    public abstract void use();
}
