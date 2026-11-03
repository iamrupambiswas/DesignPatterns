package Behavioral.ChainOfResponsibility.ExpenseHandler;

public class Ceo extends Approver{
    @Override 
    public void handle(Expense e) {
        if(e.amount < 200000) {
            System.out.println("APPROVED: CEO approved expense for " + e.employee + " of amount $" + e.amount);
        } else {
            passToNext(e);
        }
    }
}
