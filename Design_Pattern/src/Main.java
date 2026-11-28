import Creational.Singleton.Car;


public class Main {
    public static void main(String[] args) {
        Car a = Car.getInstance("KIA", "KIA-motors", 2008);
        Car b = Car.getInstance("Civic", "Honda", 2015);
        System.out.println(a.getTitle());
        System.out.println(b.getTitle());
//        System.out.println(a.getTitle());

    }
}