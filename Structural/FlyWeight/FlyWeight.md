# Flyweight

> **In one line:** share the common data so many objects use less memory.

## Real-life story
A forest has one million trees but few kinds. Store "Oak, Green" once. Each tree only remembers its place.

## The problem
```java
new Tree(10, 20, "Oak", "Green");
new Tree(50, 60, "Oak", "Green"); // same details stored again
```
In a real game, the repeated part could be a large picture.

## The fix
| Data | Meaning | In your code |
|---|---|---|
| **Intrinsic** | Shared, same for many | `name`, `color` in `TreeType` |
| **Extrinsic** | Different for each object | `x`, `y` in `Tree` |

`TreeFactory` returns an existing `TreeType` if it has one.

## Code
```java
// TreeType.java
public class TreeType {
    private String name;
    private String color;

    public TreeType(String name, String color) {
        this.name = name;
        this.color = color;
    }

    public void draw(int x, int y) {
        System.out.println("Drawing tree of type: " + name + " with color: " + color + " at position (" + x + ", " + y + ")");
    }
}

// TreeFactory.java
public class TreeFactory {
    private static final Map<String, TreeType> treeTypes = new HashMap<>();

    public static TreeType getTreeType(String name, String color) {
        String key = name + "-" + color;

        if (!treeTypes.containsKey(key)) {
            treeTypes.put(key, new TreeType(name, color));
            System.out.println("Creating new TreeType: " + name + " with color: " + color);
        }

        return treeTypes.get(key);
    }
}

// Tree.java
public class Tree {
    private int x;
    private int y;
    private TreeType type;

    public Tree(int x, int y, TreeType type) {
        this.x = x;
        this.y = y;
        this.type = type;
    }

    public void draw() {
        type.draw(x, y);
    }
}

// Main.java
public class Main {
    public static void main(String[] args) {
        TreeType Oak = TreeFactory.getTreeType("Oak", "Green");
        TreeType Pine = TreeFactory.getTreeType("Pine", "Dark Green");

        Tree tree1 = new Tree(10, 20, Oak);
        Tree tree2 = new Tree(30, 40, Pine);
        Tree tree3 = new Tree(50, 60, Oak); // Reusing the Oak TreeType
        Tree tree4 = new Tree(70, 80, Pine); // Reusing the Pine TreeType

        tree1.draw();
        tree2.draw();
        tree3.draw();
        tree4.draw();
    }
}
```
Run it from the repo root:
```bash
javac -d /tmp/dp Structural/FlyWeight/GameTree/*.java && java -cp /tmp/dp Main
```
Output:
```text
Creating new TreeType: Oak with color: Green
Creating new TreeType: Pine with color: Dark Green
Drawing tree of type: Oak with color: Green at position (10, 20)
Drawing tree of type: Pine with color: Dark Green at position (30, 40)
Drawing tree of type: Oak with color: Green at position (50, 60)
Drawing tree of type: Pine with color: Dark Green at position (70, 80)
```

Four trees, but only **two** `TreeType` objects.

## In Java and Spring
- The Java String pool shares text literals.
- `Integer.valueOf()` shares values from -128 to 127.
- Spring does not have a well-known direct example. Its shared singleton beans save objects, but are not really Flyweights.

## When to use it
- **Use it** for a huge number of objects with much repeated data.
- **Avoid it** for a few objects. It adds work for little gain.

## Remember
- Shared data must **never change**. Changing one oak type would change every oak.
- `HashMap` is not safe for many threads. Use `ConcurrentHashMap.computeIfAbsent()` there.
- A cache that never removes items can keep growing.

## Interview questions
**Intrinsic or extrinsic?** Intrinsic is shared. Extrinsic belongs to each use.

**Why is `Integer a = 127, b = 127; a == b` true, but for 128 usually false?** Java shares small `Integer` values. Use `equals()` to compare them.

**Flyweight or Singleton?** Flyweight has one shared object per **kind**. Singleton has one per **class**.

**Flyweight or object pool?** Many users share a Flyweight at the same time. A pool lends an object to one user and takes it back.
