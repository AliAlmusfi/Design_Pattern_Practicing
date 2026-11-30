package Creational.Prototype;

import java.util.ArrayList;
import java.util.List;

public abstract class Vehicle {
    private String model ;
    private String brand;
    private String color;

    public Vehicle(String model, String brand, String color) {
        this.model = model;
        this.brand = brand;
        this.color = color;
    }

    public Vehicle(Vehicle vehicle) {
        this.model = vehicle.model;
        this.brand = vehicle.brand;
        this.color = vehicle.color;
    }

    public abstract Vehicle clone();
    public List<Vehicle> clone(List<Vehicle> vehicles){
        List<Vehicle> copyList = new ArrayList<>();
        for (Vehicle vehicle : vehicles) {
            copyList.add(vehicle.clone());
        }
        return copyList;
    }

    public String getModel() {
        return model;
    }

    public String getBrand() {
        return brand;
    }

    public String getColor() {
        return color;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public void setColor(String color) {
        this.color = color;
    }
}
