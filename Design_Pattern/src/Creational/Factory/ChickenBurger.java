package Creational.Factory;

public class ChickenBurger implements Sandwich{
    @Override
    public String getName() {
        return "Chicken Burger";
    }

    @Override
    public int getCalories() {
        return 200;
    }

    @Override
    public void prepare() {
        System.out.println(getName() + " is preparing with ketchup, mayo and mozzarella. (" + getCalories() + " cal)");
    }
//    public ChickenBurger(){
//        setName("Chicken Burger");
//        setCalories(200);
//        setKetchup("Ketchup");
//        setMionez("Mionez");
//        setMozzarella("Mozzarella");
//    }
}
