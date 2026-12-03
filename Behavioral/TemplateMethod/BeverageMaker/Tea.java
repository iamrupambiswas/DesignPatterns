package Behavioral.TemplateMethod.BeverageMaker;

public class Tea extends HotBeverage {

    @Override
    protected void brew() {
        System.out.println("Steeping tea leaves");
    }

    @Override
    protected void addExtras() {
        System.out.println("Adding lemon");
    }
}
