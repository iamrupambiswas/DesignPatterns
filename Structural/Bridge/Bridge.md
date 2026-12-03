# Bridge

> **In one line:** when two things vary separately, connect them with a field, not with inheritance.

## Real-life story
One remote style can work with a Sony or Samsung TV. A company can improve remotes without rebuilding TVs.

## The problem
```text
BasicSonyRemote   SmartSonyRemote
BasicSamsungRemote   SmartSamsungRemote
```
2 remotes x 2 TVs = 4 classes. With 5 remotes and 10 TVs you need **50**. With Bridge you need 5 + 10 = **15**, plus the two base types.

## The fix
| Side | In your code |
|---|---|
| What you use (abstraction) | `Remote`: Basic, Smart |
| What does the work (implementation) | `Device`: Sony, Samsung |
| The bridge | the `device` field inside `Remote` |

## Code
```java
// Device.java
public interface Device {
    void turnOn();
    void openApp(String app);
}

// SonyTv.java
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

// SamsungTv.java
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

// Remote.java
public abstract class Remote {

    protected final Device device; // the bridge

    protected Remote(Device device) {
        this.device = device;
    }

    public abstract void use();
}

// BasicRemote.java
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

// SmartRemote.java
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

// Main.java
public class Main {
    public static void main(String[] args) {
        Remote basicSony = new BasicRemote(new SonyTv());
        Remote smartSamsung = new SmartRemote(new SamsungTv());

        basicSony.use();
        smartSamsung.use();
    }
}
```
Run it from the repo root:
```bash
javac -sourcepath . -d /tmp/dp Structural/Bridge/RemoteAndDevice/*.java && java -cp /tmp/dp Structural.Bridge.RemoteAndDevice.Main
```
Output:
```text
Using basic remote!
Sony TV: turned on
Using smart remote!
Samsung TV: turned on
Samsung TV: opening YouTube
```

## Second example: shape and color
A shape holds a color, so any shape can use any color.

```java
// Color.java
public interface Color {
    void applyColor();
}

// Shape.java
public abstract class Shape {
    protected Color color;

    public Shape(Color color) {
        this.color = color;
    }

    abstract void draw();
}

// Circle.java
public class Circle extends Shape {

    public Circle(Color color) {
        super(color);
    }

    @Override
    void draw() {
        System.out.println("Drawing circle!");
        color.applyColor();
    }
    
}
```
Run it from the repo root:
```bash
javac -d /tmp/dp Structural/Bridge/ColorAndShape/*.java && java -cp /tmp/dp Main
```
Output:
```text
Drawing circle!
Applying red color
Drawing square!
Applying blue color
```

## In Java and Spring
- Java: JDBC is a common example. Your code uses the JDBC API while different drivers talk to different databases.
- Spring: `JdbcTemplate` works with any `DataSource`.

## When to use it
- **Use it** when you can say "X can be combined with any Y."
- **Avoid it** when only one side changes. A normal interface is enough.

## Remember
- Keyword: **two things that grow separately**.
- The high-level side (`Remote`) holds the low-level side (`Device`).
- Multiplication of classes becomes addition.

## Interview questions
**Bridge or Adapter?** Bridge is planned early to keep two sides separate. Adapter fixes a mismatch later.

**Bridge or Strategy?** The code looks similar. Bridge separates two class families. Strategy swaps one algorithm.

**How do you spot the need for it?** Class names join two ideas, such as `RedCircle`, `BlueCircle`, and `RedSquare`.
