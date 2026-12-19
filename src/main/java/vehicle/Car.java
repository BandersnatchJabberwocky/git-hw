package main.java.vehicle;

/**
 * Класс-наследник Vehicle (Легковая машина).
 */
public class Car extends Vehicle implements Refuelable {
    private int passengers;

    public Car(String brand, int year) {
        super(brand, year);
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
    public double getFuelLevel() {
        return fuelLevel;
    }

    public void carryPassengers(int n) {
        passengers = n;
    }
}
