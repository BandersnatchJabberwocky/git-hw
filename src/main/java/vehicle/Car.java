package main.java.vehicle;

/**
 * Класс-наследник Vehicle (Легковая машина).
 */
public class Car extends Vehicle implements Refuelable {
    private final FuelType fuelType;
    private int passengers;

    public Car(String brand, int year) {
        super(brand, year, VehicleType.CAR);
        this.fuelType = FuelType.PETROL;
    }

    public Car(String brand, int year, FuelType fuelType) {
        super(brand, year, VehicleType.CAR);
        this.fuelType = fuelType;
    }

    @Override
    public void move() {
        if (fuelLevel > 0) {
            System.out.println(brand + " едет по шоссе, пассажиров: " + passengers);
            fuelLevel = Math.max(0, fuelLevel - fuelConsumption());
        }
        else {
            System.out.println("Израсходовано топливо - движение невозможно!");
        }
    }

    @Override
    public double fuelConsumption() {
        return 7.5;
    }

    @Override
    public void refuel(double amount) {
        fuelLevel = Math.min(100, fuelLevel + amount);
    }

    @Override
    public FuelType getFuelType() {
        return fuelType;
    }

    public void carryPassengers(int n) {
        passengers = n;
    }
}
