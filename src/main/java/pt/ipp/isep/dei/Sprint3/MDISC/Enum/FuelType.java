package pt.ipp.isep.dei.Sprint3.MDISC.Enum;

/**
 * Represents the different types of fuel that can be used.
 * Each enum constant represents a specific fuel type with a human-readable name.
 */
public enum FuelType {
    /**
     * Steam-powered fuel type.
     */
    STEAM("Steam"),

    /**
     * Diesel-powered fuel type.
     */
    DIESEL("Diesel"),

    /**
     * Electricity-powered fuel type.
     */
    ELECTRICITY("Electricity");

    private final String name;

    /**
     * Constructs a FuelType enum constant with the specified name.
     *
     * @param name the human-readable name of the fuel type
     * @throws NullPointerException if the name is null
     * @throws IllegalArgumentException if the name is blank
     */
    FuelType(String name) {
        if(name == null) {
            throw new NullPointerException("Name cannot be null");
        } else if(name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be blank");
        }
        this.name = name;
    }

    /**
     * Returns the human-readable name of the fuel type.
     *
     * @return the name of the fuel type
     */
    public String getName() {
        return this.name;
    }
}
