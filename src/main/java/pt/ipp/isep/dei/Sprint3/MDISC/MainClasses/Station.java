package pt.ipp.isep.dei.Sprint3.MDISC.MainClasses;

import pt.ipp.isep.dei.Sprint3.MDISC.Enum.StationTypeEnum;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a station in the railway network.
 * A station can be of different types (Depot, Terminal, or regular Station)
 * and maintains connections to other stations via railway lines.
 */
public class Station {
    private String name;
    private StationTypeEnum type;
    private boolean isTerminal;
    private boolean isDepot;
    private final List<RailwayLine> connectedLines;

    /**
     * Constructs a new Station with the specified name and type.
     *
     * @param name the name of the station (cannot be null or blank)
     * @param type the type of the station (cannot be null)
     * @throws IllegalArgumentException if name is null or blank
     * @throws NullPointerException if type is null
     */
    public Station(String name, StationTypeEnum type) {
        this.name = name;
        this.type = type;
        if (type == StationTypeEnum.DEPOT) {
            this.isDepot = true;
        } else if (type == StationTypeEnum.TERMINAL) {
            this.isTerminal = true;
        }
        this.connectedLines = new ArrayList<>();
    }

    /**
     * Checks if this station is a terminal.
     *
     * @return true if this station is a terminal, false otherwise
     */
    public boolean isTerminal() {
        return isTerminal;
    }

    /**
     * Checks if this station is a depot.
     *
     * @return true if this station is a depot, false otherwise
     */
    public boolean isDepot() {
        return isDepot;
    }

    /**
     * Gets the name of this station.
     *
     * @return the station name
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of this station.
     *
     * @param name the new name for the station (cannot be null or blank)
     * @throws IllegalArgumentException if name is null or blank
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets the type of this station.
     *
     * @return the station type
     */
    public StationTypeEnum getType() {
        return type;
    }

    /**
     * Sets the type of this station and updates the terminal/depot flags accordingly.
     *
     * @param type the new type for the station (cannot be null)
     * @throws NullPointerException if type is null
     */
    public void setType(StationTypeEnum type) {
        this.type = type;
        // Update the type-specific flags for terminal and depot
        this.isDepot = (type == StationTypeEnum.DEPOT);
        this.isTerminal = (type == StationTypeEnum.TERMINAL);
    }

    /**
     * Gets the list of railway lines connected to this station.
     *
     * @return an unmodifiable list of connected railway lines
     */
    public List<RailwayLine> getConnectedLines() {
        return connectedLines;
    }

    /**
     * Adds a connected railway line to this station.
     *
     * @param line the railway line to add (cannot be null)
     * @throws NullPointerException if line is null
     */
    public void addConnectedLine(RailwayLine line) {
        connectedLines.add(line);
    }
}
