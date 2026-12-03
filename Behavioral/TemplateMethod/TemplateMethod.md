# Template Method

> **In one line:** the parent fixes the order of steps; children fill in some steps.

## Real-life story
Tea and coffee use one recipe: boil, brew, pour, add extras. Only some steps differ.

## The problem
```java
class Tea    { void make() { boil(); steep(); pour(); lemon(); } }
class Coffee { void make() { boil(); brew();  pour(); sugar(); } }
```
Boiling and pouring are repeated, and someone may put the steps in the wrong order.

## The fix
| Part | In your code |
|---|---|
| Fixed recipe | `prepare()`, marked `final` |
| Shared steps | `boilWater()`, `pourInCup()` |
| Must be filled in | `brew()`, `addExtras()` |
| Optional step (hook) | `wantsExtras()` |

## Code
```java
// HotBeverage.java
public abstract class HotBeverage {

    // The template method: final, so the order of steps cannot change
    public final void prepare() {
        boilWater();
        brew();
        pourInCup();
        if (wantsExtras()) {
            addExtras();
        }
    }

    private void boilWater() {
        System.out.println("Boiling water");
    }

    private void pourInCup() {
        System.out.println("Pouring into cup");
    }

    protected abstract void brew();

    protected abstract void addExtras();

    // Hook: subclasses may override it, but do not have to
    protected boolean wantsExtras() {
        return true;
    }
}

// Tea.java
public class Tea extends HotBeverage {

    @Override
    protected void brew() {
        System.out.println("Steeping tea leaves");
    }

    @Override
    protected void addExtras() {
        System.out.println("Adding lemon");
    }
}

// BlackCoffee.java
public class BlackCoffee extends HotBeverage {

    @Override
    protected void brew() {
        System.out.println("Brewing coffee powder");
    }

    @Override
    protected void addExtras() {
        System.out.println("Adding milk and sugar");
    }

    @Override
    protected boolean wantsExtras() {
        return false;
    }
}

// Main.java
public class Main {
    public static void main(String[] args) {
        HotBeverage tea = new Tea();
        tea.prepare();

        System.out.println();

        HotBeverage coffee = new BlackCoffee();
        coffee.prepare();
    }
}
```
Run it from the repo root:
```bash
javac -sourcepath . -d /tmp/dp Behavioral/TemplateMethod/BeverageMaker/*.java && java -cp /tmp/dp Behavioral.TemplateMethod.BeverageMaker.Main
```
Output:
```text
Boiling water
Steeping tea leaves
Pouring into cup
Adding lemon

Boiling water
Brewing coffee powder
Pouring into cup
```

`BlackCoffee` says no to extras, so milk and sugar are skipped.

## In Java and Spring
- Java: `AbstractList` provides much of a list; you fill in `get()` and `size()`.
- Servlet: `HttpServlet.service()` calls `doGet()` or `doPost()`.
- Spring: `OncePerRequestFilter` asks you to fill in `doFilterInternal()`.
- `JdbcTemplate` has the same spirit but uses callbacks instead of subclasses.

## When to use it
- **Use it** when several classes share the same steps in the same order.
- **Avoid it** when the order itself changes often.

## Remember
- Make the recipe method `final`.
- The parent calls the child: "Don't call us, we'll call you." This is the Hollywood Principle.
- Too many required steps make subclasses painful.

## Interview questions
**Template Method or Strategy?** Template Method changes steps with inheritance. Strategy swaps a behavior with composition.

**Abstract step or hook?** A child must fill in an abstract step. A hook already has a default.

**How is Factory Method related?** Factory Method is often one step in a Template Method. Your `ImportJob.run()` shows this.
