package Behavioral.ChainOfResponsibility.ExpenseHandler;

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
