package Behavioral.TemplateMethod.BeverageMaker;

public class Main {
    public static void main(String[] args) {
        HotBeverage tea = new Tea();
        tea.prepare();

        System.out.println();

        HotBeverage coffee = new BlackCoffee();
        coffee.prepare();
    }
}
