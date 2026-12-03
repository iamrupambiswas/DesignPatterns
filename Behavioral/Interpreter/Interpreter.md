# Interpreter

> **In one line:** turn rules of a tiny language into objects and work out the answer.

## Real-life story
In music, each written note has a meaning. A musician reads the notes and turns them into sound.

## The problem
A calculator with one long method for every possible sum soon becomes a mess.

## The fix
| Part | In your code |
|---|---|
| Expression | `Expression` |
| Simple value (terminal) | `NumberExpression` |
| Made of others (non-terminal) | `AddExpression`, `SubtractExpression` |

```text
      -
     / \
    +   3
   / \
 10   5
```

## Code
```java
// Expression.java
public interface Expression {
    int interpret();
}

// NumberExpression.java
public class NumberExpression implements Expression {

    private final int value;

    public NumberExpression(int value) {
        this.value = value;
    }

    @Override
    public int interpret() {
        return value;
    }
}

// AddExpression.java
public class AddExpression implements Expression {

    private final Expression left;
    private final Expression right;

    public AddExpression(Expression left, Expression right) {
        this.left = left;
        this.right = right;
    }

    @Override
    public int interpret() {
        return left.interpret() + right.interpret();
    }
}

// SubtractExpression.java
public class SubtractExpression implements Expression {

    private final Expression left;
    private final Expression right;

    public SubtractExpression(Expression left, Expression right) {
        this.left = left;
        this.right = right;
    }

    @Override
    public int interpret() {
        return left.interpret() - right.interpret();
    }
}

// Main.java
public class Main {
    public static void main(String[] args) {
        Expression expression = new SubtractExpression(
            new AddExpression(new NumberExpression(10), new NumberExpression(5)),
            new NumberExpression(3)
        );

        System.out.println("(10 + 5) - 3 = " + expression.interpret());
    }
}
```
Run it from the repo root:
```bash
javac -sourcepath . -d /tmp/dp Behavioral/Interpreter/Calculator/*.java && java -cp /tmp/dp Behavioral.Interpreter.Calculator.Main
```
Output:
```text
(10 + 5) - 3 = 12
```

We build the tree by hand. Reading the text `"(10 + 5) - 3"` into a tree is **parsing**, a separate job.

## In Java and Spring
- Java: `Pattern` understands regular expressions.
- Spring Expression Language (SpEL): `@Value("#{10 + 5}")`.

## When to use it
- **Use it** for a very small, stable set of rules.
- **Avoid it** for a large language. Use a parser tool.

## Remember
- It is rarely asked. Know the idea and one example.
- The expression tree is also a Composite.
- Never interpret code from strangers without strict limits.

## Interview questions
**Terminal or non-terminal?** Terminal is a final value, such as 10. Non-terminal contains other expressions, such as addition.

**Does this pattern include parsing?** No. It starts once the expression tree exists.

**Where is it used?** Search filters, simple rules, regular expressions, and SpEL.
