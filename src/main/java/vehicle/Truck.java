package main.java.vehicle;

public class Truck extends Vehicle {
    private final double maxLoad;
    private double currentLoad;

    public Truck(String brand, int year, double maxLoad) {
        super(brand, year);
        this.maxLoad = maxLoad;
    }
}
