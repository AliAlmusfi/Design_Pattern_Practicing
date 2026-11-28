package Creational.Factory;

public abstract class SandwichShop {
    protected abstract Sandwich createSandwich();

    public final Sandwich orderSandwich (){
        Sandwich s = createSandwich();
        s.prepare();
        System.out.println("Order complete : " + s.getName());
        return s;
    }


}
