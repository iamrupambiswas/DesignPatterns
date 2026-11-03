package Behavioral.ChainOfResponsibility.ExpenseHandler;

public class Expense {
    final String employee;
    final double amount;

    public Expense(String employee, double amount) {
        this.employee = employee;
        this.amount = amount;
    }
}
