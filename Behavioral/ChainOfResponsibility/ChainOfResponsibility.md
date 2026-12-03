# Chain of Responsibility

> **In one line:** pass a request along a line until someone handles it.

## Real-life story
You submit an expense. A team lead approves small amounts, then it goes to a manager, director, or CEO.

## The problem
```java
if (amount < 1000) { /* team lead */ }
else if (amount < 10000) { /* manager */ }
else if (amount < 50000) { /* director */ }
```
One class knows every approver and rule.

## The fix
Each approver asks: "Can I handle this?" If not, pass it on.

```text
TeamLead -> Manager -> Director -> CEO -> Rejected
 <1,000     <10,000   <50,000   <200,000
```

## Code
```java
// Expense.java
public class Expense {
    final String employee;
    final double amount;

    public Expense(String employee, double amount) {
        this.employee = employee;
        this.amount = amount;
    }
}

// Approver.java
abstract class Approver {
    private Approver next;

    public Approver setNext(Approver next) {
        this.next = next;
        return next;
    }

    public abstract void handle(Expense e);

    public void passToNext(Expense e) {
        if (next != null) {
            next.handle(e);
        } else {
            System.out.println("REJECTED: No approver can approve this expense for " + e.employee + " of amount $" + e.amount);
        }
    }
}

// TeamLead.java
public class TeamLead extends Approver {
    @Override 
    public void handle(Expense e) {
        if(e.amount < 1000) {
            System.out.println("APPROVED: Team Lead approved expense for " + e.employee + " of amount $" + e.amount);
        } else {
            passToNext(e);
        }
    }
}

// Main.java
public class Main {
    public static void main(String[] args) {

        Approver chain = new TeamLead();
        chain.setNext(new Manager())
             .setNext(new Director())
             .setNext(new Ceo());

        chain.handle(new Expense("Asha", 500));       // Team lead approved
        chain.handle(new Expense("Ravi", 7_500));     // Manager approved
        chain.handle(new Expense("Meera", 120_000));  // CEO approved
        chain.handle(new Expense("Karan", 900_000));  // REJECTED
    }
}
```
Run it from the repo root:
```bash
javac -sourcepath . -d /tmp/dp Behavioral/ChainOfResponsibility/ExpenseHandler/*.java && java -cp /tmp/dp Behavioral.ChainOfResponsibility.ExpenseHandler.Main
```
Output:
```text
APPROVED: Team Lead approved expense for Asha of amount $500.0
APPROVED: Manager approved expense for Ravi of amount $7500.0
APPROVED: CEO approved expense for Meera of amount $120000.0
REJECTED: No approver can approve this expense for Karan of amount $900000.0
```

`Manager`, `Director`, and `Ceo` differ only in their limit and message.

## In Java and Spring
- Java Servlet filters: each calls `chain.doFilter()` to continue.
- Spring Security: `SecurityFilterChain` checks a request in steps.

## When to use it
- **Use it** when the handler is not known ahead, or the steps can change.
- **Avoid it** when exactly one known class always handles the request.

## Remember
- `setNext()` returns **next**, so calls can be chained. Keep the first handler in `chain`.
- Always decide what happens at the end. Yours prints `REJECTED`.
- Limits use `<`: exactly 1,000 goes to the manager.
- Order matters. If the CEO came first, the CEO would approve small expenses too.

## Interview questions
**Must only one handler act?** In the classic version, usually yes. In filters, several may act.

**What if nobody handles it?** Add a default ending, such as reject or throw an error.

**Chain or Decorator?** Either may link objects. A chain handler may stop the request. A Decorator normally always calls the wrapped object.

**Where is it used?** Login checks, request filters, support levels, and approval systems.
