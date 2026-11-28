package Creational.Factory;

public class ChickenBurgerShop extends  SandwichShop{
    @Override
    protected Sandwich createSandwich() {
        return new ChickenBurger();
    }
}
