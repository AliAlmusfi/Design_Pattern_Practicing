package Creational.Builder;

public class Executor {
    public static void main(String[] args) {
        CarBuilder car = new CarBuilder();
        car.Id(1212).Automatic(true).Color("Red").Model("Toyota").High(123.5).Brand("Highs").Build();
    }
}
