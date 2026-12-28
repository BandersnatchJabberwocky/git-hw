package main.java.vehicle;

/**
 * Абстрактный базовый класс.
 */
public abstract class Vehicle {
    protected final String brand;
    protected final int year;
    protected final VehicleType type;
    protected double fuelLevel = 100;

    protected Vehicle(String brand, int year, VehicleType type) {
        this.brand = brand;
        this.year = year;
        this.type = type;
    }

    public abstract void move();

    public abstract double fuelConsumption();

    public String getBrand() {
        return brand;
    }

    public int getYear() {
        return year;
    }

    public VehicleType getType() {
        return type;
    }

    public double getFuelLevel() {
        return fuelLevel;
    }

    /**
     * Налог = базовая ставка × множитель из enum.
     */
    public double calculateTax(double baseRate) {
        return baseRate * type.getTaxMultiplier();
    }

    public String getInfo() {
        return String.format("[%s] %s (%d), топливо: %.0f%%",
                type.getDisplayName(), brand, year, fuelLevel);
    }
}
