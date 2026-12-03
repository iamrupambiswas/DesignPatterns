# Prototype

> **In one line:** make a new object by copying an existing one.

## Real-life story
You fill in one form, photocopy it, and change only the name on each copy.

## The problem
```java
Soldier enemy1 = new Soldier("Enemy 1", 100, 20);
Soldier enemy2 = new Soldier("Enemy 2", 100, 20);
```
We repeat the setup each time. If setup is slow, such as loading a 3D model, we also pay that cost each time.

## The fix
The object knows how to copy itself. Make one ready object, then call `clone()`.

## Code
```java
// Prototype.java
public interface Prototype<T> {
    T clone();
}

// Soldier.java
public class Soldier implements Prototype<Soldier> {

    String name;
    int health;
    int attack;

    public Soldier(String name, int health, int attack) {
        this.name = name;
        this.health = health;
        this.attack = attack;
    }

    @Override
    public Soldier clone() {
        return new Soldier(this.name, this.health, this.attack);
    }

    void display() {
        System.out.println("Soldier Name: " + name);
        System.out.println("Health: " + health);
        System.out.println("Attack: " + attack);
    }
}

// Main.java
public class Main {
    public static void main(String args[]) {
        Soldier prototype = new Soldier("Prototype", 100, 20);

        Soldier enemy1 = prototype.clone();
        enemy1.name = "Enemy 1";

        Soldier enemy2 = prototype.clone();
        enemy2.name = "Enemy 2";

        prototype.display();
        enemy1.display();
        enemy2.display();
    }
}
```
Run it from the repo root:
```bash
javac -sourcepath . -d /tmp/dp Creational/Prototype/Soldier/*.java && java -cp /tmp/dp Creational.Prototype.Soldier.Main
```
Output:
```text
Soldier Name: Prototype
Health: 100
Attack: 20
Soldier Name: Enemy 1
Health: 100
Attack: 20
Soldier Name: Enemy 2
Health: 100
Attack: 20
```

Changing `enemy1.name` does not change the prototype.

## Shallow copy and deep copy
Suppose a soldier also had a `List<String> weapons` (not in your code):
```java
copy.weapons = this.weapons;                  // shared list
copy.weapons = new ArrayList<>(this.weapons); // separate list
```
- **Shallow:** the copy points at the same inner object. Giving one soldier a sword gives it to both.
- **Deep:** the inner objects that can change are copied too.

Your `Soldier` has only a `String` and numbers. Strings cannot change, so a simple copy is safe.

## In Java and Spring
- Java: `Object.clone()` and copy constructors such as `new ArrayList<>(oldList)`.
- Spring: `@Scope("prototype")` gives a new bean each time one is requested. It **does not copy** an old bean, despite the name.

## When to use it
- **Use it** when setup is expensive or objects are nearly identical.
- **Avoid it** when a constructor is easy, or the object holds files or connections.

## Remember
- Always ask: "Is there an inner object that can change?" If yes, think about a deep copy.
- A copy constructor is often clearer than Java's `Cloneable`.

## Interview questions
**Shallow or deep copy?** Shallow shares inner objects. Deep copies those that can change.

**Why is `Cloneable` disliked?** It has no `clone()` method, skips constructors, and is shallow by default.

**Why does your `Soldier` not use `Cloneable`?** It has its own `Prototype<T>` interface and makes the copy with a constructor.

**What happens when a singleton Spring bean receives a prototype bean?** It normally receives it once and keeps it. Use `ObjectProvider` to get a new one each time.
