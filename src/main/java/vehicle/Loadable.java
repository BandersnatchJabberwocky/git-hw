package main.java.vehicle;

/**
 * Интерфейс (Загружаемый).
 */
public interface Loadable {
    void load(double weight);

    double getMaxLoad();
}
