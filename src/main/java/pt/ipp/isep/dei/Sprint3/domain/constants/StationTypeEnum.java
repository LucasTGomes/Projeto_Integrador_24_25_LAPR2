package pt.ipp.isep.dei.Sprint3.domain.constants;

/**
 * Enum representing different types of stations with associated properties.
 */
public enum StationTypeEnum {
    DEPOT("Depot", 10000, 3),
    STATION("Station", 25000, 4),
    TERMINAL("Terminal", 50000, 5);

    private final String name;
    private final int cost;
    private final int radius;

    /**
     * Constructs a StationTypeEnum with specified name, cost, and radius.
     *
     * @param name the name of the station type
     * @param cost the cost associated with the station type
     * @param radius the operational radius of the station type
     */
    StationTypeEnum(String name, int cost, int radius) {
        this.name = name;
        this.cost = cost;
        this.radius = radius;
    }

    /**
     * Returns the name of the station type.
     *
     * @return station type name
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the cost of the station type.
     *
     * @return station type cost
     */
    public int getCost() {
        return cost;
    }

    /**
     * Returns the operational radius of the station type.
     *
     * @return station type radius
     */
    public int getRadius() {
        return radius;
    }
}

