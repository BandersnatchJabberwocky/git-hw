package main.java.vehicle;

/**
 * Интерфейс (Заправляемый).
 */
public interface Refuelable {
    void refuel(double amount);

    double getFuelLevel();

    FuelType getFuelType();
}
