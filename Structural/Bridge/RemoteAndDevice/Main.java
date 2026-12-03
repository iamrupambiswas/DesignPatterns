package Structural.Bridge.RemoteAndDevice;

public class Main {
    public static void main(String[] args) {
        Remote basicSony = new BasicRemote(new SonyTv());
        Remote smartSamsung = new SmartRemote(new SamsungTv());

        basicSony.use();
        smartSamsung.use();
    }
}
