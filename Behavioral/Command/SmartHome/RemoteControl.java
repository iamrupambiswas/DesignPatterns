package Behavioral.Command.SmartHome;

import java.util.ArrayDeque;
import java.util.Deque;

public class RemoteControl {

    private final Deque<Command> history = new ArrayDeque<>();

    public void press(Command command) {
        command.execute();
        history.push(command);
    }

    public void undo() {
        if (history.isEmpty()) {
            System.out.println("Nothing to undo");
            return;
        }
        history.pop().undo();
    }
}
