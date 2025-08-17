package pt.ipp.isep.dei.Sprint3.domain.constants;

/**
 * Enum representing different types of buildings that can be added to stations in the railway simulator.
 * Each building type has a name, cost, replacement relationship, and availability year.
 */
public enum BuildingTypeEnum {
    Building("Building", 0, 0, null, 0),
    Telegraph("Telegraph", 0.05, 10000, null, 1850),
    Telephone("Telephone", 0.10, 20000, Telegraph, 1900),
    Cafe_Small("Small Cafe", 0.05, 15000, null, 1845),
    Cafe_Large("Large Cafe", 0.10, 30000, Cafe_Small, 1851),
    Post_Office("Post Office", 0.05, 18000, null, 1850),
    Silo("Silo",0.05, 20000, null, 1550),
    Liquid_Store("Liquid Store", 0.05, 30000, null, 1550),
    Customs("Customs",0.05, 40000, null, 1550),
    Hotel_Small("Small Hotel", 0.05, 50000, null, 1850),
    Hotel_Large("Large Hotel", 0.10, 90000, Hotel_Small, 1900);

    private final String name;
    private final double bonus;
    private final double cost;
    private final BuildingTypeEnum replacesBuildings;
    private final int availableYear;

    /**
     * Constructs a BuildingTypeEnum with the specified properties.
     *
     * @param name            the display name of the building
     * @param cost            the cost to build or upgrade to this building
     * @param replacesBuildings the building type this replaces, or null if it doesn't replace any
     * @param availableYear   the year from which this building becomes available
     */
    BuildingTypeEnum(String name, double bonus, double cost, BuildingTypeEnum replacesBuildings ,int availableYear) {
        this.name = name;
        this.bonus = bonus;
        this.cost = cost;
        this.replacesBuildings = replacesBuildings;
        this.availableYear = availableYear;
    }

    /**
     * Gets the display name of the building.
     *
     * @return the name of the building
     */
    public String getName() {
        return name;
    }

    /**
     * Gets the bonus offered by the building
     *
     * @return the bonus of the building
     */
    public double getBonus() {
        return bonus;
    }

    /**
     * Gets the cost to build or upgrade to this building.
     *
     * @return the cost of the building
     */
    public double getCost() {
        return cost;
    }

    /**
     * Gets the building type that this building replaces.
     *
     * @return the building type replaced by this one, or null if it doesn't replace any
     */
    public BuildingTypeEnum getReplacesBuildings() {
        return replacesBuildings;
    }

    /**
     * Gets the year from which this building becomes available.
     *
     * @return the availability year of the building
     */
    public int getAvailableYear() {
        return availableYear;
    }
}
