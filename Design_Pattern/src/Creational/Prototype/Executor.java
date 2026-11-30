package Creational.Prototype;

public class Executor{
    public static void main(String[] args) {
        Car car1 = new Car("Civic" , "Kia" , "Black" , 1200);
        Car car2 = car1.clone();
        car2.setBrand("Honda");
        car2.setTopSpeed(3000);
        System.out.println("Car 2 : "+car2.getModel() +" - "+ car2.getBrand() +" - "+ car2.getColor() +" - "+ car2.getTopSpeed());
        System.out.println("Car 1 : "+car1.getModel() +" - "+ car1.getBrand() +" - "+ car1.getColor() +" - "+ car1.getTopSpeed());
    }
}
