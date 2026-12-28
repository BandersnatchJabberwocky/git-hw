package main.java.vehicle;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class Garage<T extends Vehicle> {
    private final List<T> vehicles = new ArrayList<>();
    private final String name;

    public Garage(String name) {
        this.name = name;
    }

    public void add(T vehicle) {
        vehicles.add(vehicle);
    }

    public boolean remove(T v) {
        return vehicles.remove(v);
    }

    public List<T> getAll() {
        return Collections.unmodifiableList(vehicles);
    }

    public int size() {
        return vehicles.size();
    }

    /**
     * Generic-поиск по любому условию.
     */
    public List<T> findWhere(Predicate<? super T> condition) {
        return vehicles.stream().filter(condition).collect(Collectors.toList());
    }

    /**
     * Поиск по enum-типу.
     */
    public List<T> findByType(VehicleType type) {
        return findWhere(v -> v.getType() == type);
    }

    /**
     * Общая сумма налога.
     */
    public double totalTax(double baseRate) {
        return vehicles.stream().mapToDouble(v -> v.calculateTax(baseRate)).sum();
    }

    public void printReport() {
        System.out.println("\n=== Гараж: " + name + " ===");
        vehicles.forEach(v -> System.out.println("  " + v.getInfo()));
        System.out.println("Всего ТС: " + size());
    }
}
