package Behavioral.ChainOfResponsibility.ExpenseHandler;

public class Manager extends Approver {
    @Override 
    public void handle(Expense e) {
        if(e.amount < 10000) {
            System.out.println("APPROVED: Manager approved expense for " + e.employee + " of amount $" + e.amount);
        } else {
            passToNext(e);
        }
    }
    
}
