package Behavioral.ChainOfResponsibility.ExpenseHandler;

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
