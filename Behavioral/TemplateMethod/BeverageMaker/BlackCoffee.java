package Behavioral.TemplateMethod.BeverageMaker;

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
