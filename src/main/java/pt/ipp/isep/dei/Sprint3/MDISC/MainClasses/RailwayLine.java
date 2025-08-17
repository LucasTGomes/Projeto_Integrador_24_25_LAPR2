package pt.ipp.isep.dei.Sprint3.MDISC.MainClasses;

/**
 * Represents a railway line connecting two stations with specific properties.
 * This class models the connection between stations including distance and electrification status.
 */
public class RailwayLine {
    private final Station fromStation;
    private final Station toStation;
    private final boolean isElectrified;
    private final int distance;

    /**
     * Constructs a new RailwayLine between two stations.
     *
     * @param fromStation the starting station of the railway line
     * @param toStation the ending station of the railway line
     * @param isElectrified indicates whether the line has electrification
     * @param distance the distance between stations in kilometers
     * @throws IllegalArgumentException if distance is negative
     * @throws NullPointerException if either station is null
     */
    public RailwayLine(Station fromStation, Station toStation, boolean isElectrified, int distance) {
        this.fromStation = fromStation;
        this.toStation = toStation;
        this.isElectrified = isElectrified;
        this.distance = distance;
    }

    /**
     * Returns the starting station of this railway line.
     *
     * @return the starting station
     */
    public Station getFromStation() {
        return fromStation;
    }

    /**
     * Returns the ending station of this railway line.
     *
     * @return the ending station
     */
    public Station getToStation() {
        return toStation;
    }

    /**
     * Checks if this railway line is electrified.
     *
     * @return true if the line is electrified, false otherwise
     */
    public boolean isElectrified() {
        return isElectrified;
    }

    /**
     * Returns the distance of this railway line.
     *
     * @return the distance between stations in kilometers
     */
    public int getDistance() {
        return distance;
    }
}