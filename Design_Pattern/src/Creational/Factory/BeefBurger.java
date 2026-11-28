package Creational.Factory;

public class BeefBurger implements Sandwich{
    @Override
    public String getName() {
        return "Beef Burger";
    }

    @Override
    public int getCalories() {
        return 350;
    }

    @Override
    public void prepare() {
        System.out.println(getName() + " is preparing with ketchup, mayo, no mozzarella. (" + getCalories() + " cal)");
    }
//    public BeefBurger(){
//        setName("Beef Burger");
//        setCalories(350);
//        setKetchup("Ketchup");
//        setMionez("Mionez");
//        setMozzarella("No Mozzarella");
//    }
}
