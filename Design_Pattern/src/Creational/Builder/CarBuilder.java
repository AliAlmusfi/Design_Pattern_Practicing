package Creational.Builder;

public class CarBuilder {
    private int id;
    private String brand;
    private String model;
    private String color;
    private double high;
    private boolean automatic;

    public CarBuilder Id(int id){
        this.id=id;
        return this;
    }

    public  CarBuilder Brand(String brand){
        this.brand = brand;
        return this;
    }

    public CarBuilder Model(String model) {
        this.model = model;
        return this;
    }

    public CarBuilder Color(String color) {
        this.color = color;
        return this;
    }

    public CarBuilder High(double high) {
        this.high = high;
        return this;
    }

    public CarBuilder Automatic(boolean automatic) {
        this.automatic = automatic;
        return this;
    }

    public Car Build(){
        return new Car(id , brand , model ,color , high , automatic);
    }
}
