package pt.ipp.isep.dei.Sprint3.domain.constants;

public enum FuelType {
    STEAM("Steam"),
    DIESEL("Diesel"),
    ELECTRICITY("Electricity");

    private final String name;

    FuelType(String name) {
        if(name == null) {
            throw new NullPointerException("Name cannot be null");
        } else if(name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be blank");
        }
        this.name = name;
    }

    public String getName() {
        return this.name;
    }
}
