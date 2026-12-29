package main.java.vehicle;

/**
 * Класс-наследник Vehicle (Грузовик).
 */
public class Truck extends Vehicle implements Loadable, Refuelable {
    private final FuelType fuelType;
    private final double maxLoad;
    private double currentLoad;

    public Truck(String brand, int year, double maxLoad) {
        super(brand, year, VehicleType.TRUCK);
        this.fuelType = FuelType.DIESEL;
        this.maxLoad = maxLoad;
    }

    public Truck(String brand, int year, FuelType fuelType, double maxLoad) {
        super(brand, year, VehicleType.TRUCK);
        this.fuelType = fuelType;
        this.maxLoad = maxLoad;
    }

    @Override
    public void move() {
        if (fuelLevel > 0) {
            System.out.println(brand + " перевозит груз " + currentLoad + " кг");
            fuelLevel = Math.max(0, fuelLevel - fuelConsumption());
        } else {
            System.out.println("Израсходовано топливо - движение невозможно!");
        }
    }

    @Override
    public double fuelConsumption() {
        return 25.0 + currentLoad * 0.01;
    }

    @Override
    public void refuel(double amount) {
        fuelLevel = Math.min(100, fuelLevel + amount);
    }

    @Override
    public FuelType getFuelType() {
        return fuelType;
    }

    @Override
    public void load(double weight) {
        if (weight > maxLoad) {
            System.out.println("⚠ Лимит " + maxLoad + " кг превышен!");
        } else {
            currentLoad = weight;
        }
    }

    @Override
    public double getMaxLoad() {
        return maxLoad;
    }
}
