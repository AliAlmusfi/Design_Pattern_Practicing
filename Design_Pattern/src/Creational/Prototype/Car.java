package Creational.Prototype;

public class Car extends Vehicle{
    private int topSpeed;

    public Car(String model ,String brand ,String color , int topSpeed) {
        super(model , brand , color);
        this.topSpeed = topSpeed;
    }

    public Car(Car car) {
        super(car);
        this.topSpeed = car.topSpeed;
    }

    @Override
    public Car clone() {
        return new Car(this);
    }

    public int getTopSpeed() {
        return topSpeed;
    }

    public void setTopSpeed(int topSpeed) {
        this.topSpeed = topSpeed;
    }
}
