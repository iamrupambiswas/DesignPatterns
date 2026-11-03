package Behavioral.ChainOfResponsibility.ExpenseHandler;

public class Main {
    public static void main(String[] args) {
        // Approver teamLead = new TeamLead();
        // Approver manager = new Manager();
        // Approver director = new Director();
        // Approver ceo = new Ceo();

        // teamLead.setNext(manager);
        // manager.setNext(director);
        // director.setNext(ceo);

        // Expense expense1 = new Expense("Alice", 500);
        // Expense expense2 = new Expense("Bob", 7000);
        // Expense expense3 = new Expense("Charlie", 30000);
        // Expense expense4 = new Expense("David", 150000);
        // Expense expense5 = new Expense("Eve", 250000);

        // teamLead.handle(expense1);
        // teamLead.handle(expense2);
        // teamLead.handle(expense3);
        // teamLead.handle(expense4);
        // teamLead.handle(expense5);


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
