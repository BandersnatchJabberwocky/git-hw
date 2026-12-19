package main.java.vehicle;

public class Vehicle {
    protected String brand;
    protected int year;
    protected double fuelLevel = 100;

    public Vehicle(String brand, int year) {
        this.brand = brand;
        this.year  = year;
    }
}
