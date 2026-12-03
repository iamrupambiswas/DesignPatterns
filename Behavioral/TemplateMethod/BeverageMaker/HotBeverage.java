package Behavioral.TemplateMethod.BeverageMaker;

public abstract class HotBeverage {

    // The template method: final, so the order of steps cannot change
    public final void prepare() {
        boilWater();
        brew();
        pourInCup();
        if (wantsExtras()) {
            addExtras();
        }
    }

    private void boilWater() {
        System.out.println("Boiling water");
    }

    private void pourInCup() {
        System.out.println("Pouring into cup");
    }

    protected abstract void brew();

    protected abstract void addExtras();

    // Hook: subclasses may override it, but do not have to
    protected boolean wantsExtras() {
        return true;
    }
}
