package pt.ipp.isep.dei.Sprint3.domain;
import pt.ipp.isep.dei.Sprint3.domain.constants.BuildingTypeEnum;

import java.io.Serializable;
import java.util.Objects;
/**
 * Represents a building in the simulation with type, availability, and compatibility rules.
 */
public class Building implements Serializable {
    private final String name;
    private final int availableFromYear;
    private final BuildingTypeEnum type;

    /**
     * Creates a building with just the required type.
     * @param type building type (enum)
     * @throws IllegalArgumentException if type is null
     */
    public Building(BuildingTypeEnum type) {
        if (type == null) {
            throw new IllegalArgumentException("Building type cannot be null");
        }
        this.name = type.getName();
        this.type = type;
        this.availableFromYear = type.getAvailableYear();
    }

    public String getName() {
        return name;
    }

    public BuildingTypeEnum getType() {
        return type;
    }

    public int getAvailableFromYear() {
        return availableFromYear;
    }

    /**
     * Checks if building is available in given year.
     * @param year year to check
     * @return true if available in given year
     */
    public boolean isAvailable(int year) {
        return getAvailableFromYear() <= year;
    }

    /**
     * Compares buildings by type only.
     * @param o other object to compare
     * @return true if same building type
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Building)) return false;
        Building building = (Building) o;
        return Objects.equals(type, building.type);
    }

    /**
     * Generates hash code based on building type.
     * @return hash code
     */
    @Override
    public int hashCode() {
        return Objects.hash(type);
    }

    /**
     * Formats building details as string.
     * @return formatted string with name, type and available year
     */
    @Override
    public String toString() {
        return String.format("Station Building:\n Name: %s\n Type: %s\n Available Year: %d", this.name, this.type.getName(), this.availableFromYear);
    }
}

