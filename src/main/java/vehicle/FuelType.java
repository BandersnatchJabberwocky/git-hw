package main.java.vehicle;

public enum FuelType {
    PETROL("Бензин", 55.0, false),
    DIESEL("Дизель", 62.0, false),
    ELECTRIC("Электро", 12.0, true),
    HYBRID("Гибрид", 58.0, false);

    private final String displayName;
    private final double pricePerLiter;
    private final boolean ecoFriendly;

    FuelType(String displayName, double pricePerLiter, boolean ecoFriendly) {
        this.displayName = displayName;
        this.pricePerLiter = pricePerLiter;
        this.ecoFriendly = ecoFriendly;
    }

    public String getDisplayName() {
        return displayName;
    }

    public double getPricePerLiter() {
        return pricePerLiter;
    }

    public boolean isEcoFriendly() {
        return ecoFriendly;
    }
}
