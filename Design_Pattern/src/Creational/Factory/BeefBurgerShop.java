package Creational.Factory;

public class BeefBurgerShop extends SandwichShop {

    @Override
    protected Sandwich createSandwich() {
        return new BeefBurger();
    }
}
