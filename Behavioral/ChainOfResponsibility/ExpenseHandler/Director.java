package Behavioral.ChainOfResponsibility.ExpenseHandler;

public class Director extends Approver {
    @Override 
    public void handle(Expense e) {
        if(e.amount < 50000) {
            System.out.println("APPROVED: Director approved expense for " + e.employee + " of amount $" + e.amount);
        } else {
            passToNext(e);
        }
    }
    
}
