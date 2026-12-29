package main.java.vehicle;

public enum VehicleType {
    CAR("Легковой", 1.0),
    TRUCK("Грузовик", 2.5),
    BUS("Автобус", 2.0),
    MOTORCYCLE("Мотоцикл", 0.5);

    private final String displayName;
    private final double taxMultiplier;   // коэффициент налога

    VehicleType(String displayName, double taxMultiplier) {
        this.displayName = displayName;
        this.taxMultiplier = taxMultiplier;
    }

    /**
     * Поиск по отображаемому имени (пример полезного метода в enum).
     */
    public static VehicleType fromDisplayName(String name) {
        for (VehicleType t : values()) {
            if (t.displayName.equalsIgnoreCase(name)) return t;
        }
        throw new IllegalArgumentException("Неизвестный тип: " + name);
    }

    public String getDisplayName() {
        return displayName;
    }

    public double getTaxMultiplier() {
        return taxMultiplier;
    }
}
