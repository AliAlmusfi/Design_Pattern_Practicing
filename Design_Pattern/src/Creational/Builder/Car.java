package Creational.Builder;

public class Car {
    private final int id;
    private final String brand;
    private final String model;
    private final String color;
    private final double high;
    private final boolean automatic;

    public Car(int id, String brand, String model, String color, double high, boolean automatic) {
        this.id = id;
        this.brand = brand;
        this.model = model;
        this.color = color;
        this.high = high;
        this.automatic = automatic;
    }

}
