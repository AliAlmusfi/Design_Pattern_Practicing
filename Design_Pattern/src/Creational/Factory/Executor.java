package Creational.Factory;

public class Executor {
    public static void main(String[] args) {
        SandwichShop shop;
        shop = new BeefBurgerShop();
        Sandwich order = shop.orderSandwich();
    }
}
