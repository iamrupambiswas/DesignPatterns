package Behavioral.Command.SmartHome;

public class Main {
    public static void main(String[] args) {
        Light light = new Light();
        RemoteControl remote = new RemoteControl();

        remote.press(new LightOnCommand(light));
        remote.press(new LightOffCommand(light));

        remote.undo(); // undoes OFF
        remote.undo(); // undoes ON
        remote.undo(); // history is empty
    }
}
