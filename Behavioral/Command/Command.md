# Command

> **In one line:** turn an action into an object, so it can be saved, queued, or undone.

## Real-life story
A waiter writes your order on paper. The paper can wait in a queue. The waiter does not need to cook.

## The problem
```java
if (button.equals("ON")) light.turnOn();
else if (button.equals("OFF")) light.turnOff();
```
The remote knows about the light, and has no record to undo.

## The fix
| Role | In your code |
|---|---|
| Command | `Command` |
| Real commands | `LightOnCommand`, `LightOffCommand` |
| Does the work (receiver) | `Light` |
| Starts it (invoker) | `RemoteControl` |

## Code
```java
// Command.java
public interface Command {
    void execute();
    void undo();
}

// Light.java
public class Light {
    public void turnOn() {
        System.out.println("Light is ON");
    }

    public void turnOff() {
        System.out.println("Light is OFF");
    }
}

// LightOnCommand.java
public class LightOnCommand implements Command {

    private final Light light;

    public LightOnCommand(Light light) {
        this.light = light;
    }

    @Override
    public void execute() {
        light.turnOn();
    }

    @Override
    public void undo() {
        light.turnOff();
    }
}

// LightOffCommand.java
public class LightOffCommand implements Command {

    private final Light light;

    public LightOffCommand(Light light) {
        this.light = light;
    }

    @Override
    public void execute() {
        light.turnOff();
    }

    @Override
    public void undo() {
        light.turnOn();
    }
}

// RemoteControl.java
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

// Main.java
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
```
Run it from the repo root:
```bash
javac -sourcepath . -d /tmp/dp Behavioral/Command/SmartHome/*.java && java -cp /tmp/dp Behavioral.Command.SmartHome.Main
```
Output:
```text
Light is ON
Light is OFF
Light is ON
Light is OFF
Nothing to undo
```

Undo reverses the **latest** action first, so history is a stack.

## In Java and Spring
- Java: `Runnable` is an action that an `ExecutorService` can run later.
- Spring Batch: a `Tasklet` wraps work as an object to run in a step.

## When to use it
- **Use it** for undo, queues, scheduled jobs, or action history.
- **Avoid it** when a direct method call is enough.

## Remember
- Keyword: **undo, queue, or history**.
- The invoker does not know what the action really does.
- This simple undo assumes the light changed. If it was already on, undoing "on" would still turn it off. Save the old state if that matters.

## Interview questions
**What are the four roles?** Command, receiver, invoker, and client.

**How do you add redo?** Keep a second stack. Move undone commands there. Clear it after a new action.

**Command or Strategy?** Command is **what action** to run. Strategy is **how** to do a job.

**Command or Memento for undo?** Command performs the opposite action. Memento restores saved data.
