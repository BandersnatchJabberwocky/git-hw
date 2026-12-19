package main.java.vehicle;

/**
 * Абстрактный базовый класс.
 */
public abstract class Vehicle {
    protected String brand;
    protected int year;
    protected double fuelLevel = 100;

    public Vehicle(String brand, int year) {
        this.brand = brand;
        this.year = year;
    }

    // абстрактные методы — реализуют наследники
    public abstract void move();

    public abstract double fuelConsumption();

    public String getInfo() {
        return String.format("%s (%d), топливо: %.0f%%",
                brand, year, fuelLevel);
    }
}
