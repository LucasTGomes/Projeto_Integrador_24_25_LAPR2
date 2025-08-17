package pt.ipp.isep.dei.Sprint3.domain;

import pt.ipp.isep.dei.Sprint3.domain.constants.LineTypeEnum;

import java.io.Serializable;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

public class RailwayLine implements Comparable<RailwayLine>, Serializable {
    private final Station[] stations = new Station[2];
    private final double distance;
    private final LineTypeEnum lineType;
    private final boolean isElectric;

    public RailwayLine(Station station1, Station station2, LineTypeEnum lineType, boolean isElectric, double scale) {
        if(station1 == null || station2 == null || lineType == null) {
            throw new NullPointerException();
        }
        this.stations[0] = station1;
        this.stations[1] = station2;
        this.lineType = lineType;
        this.isElectric = isElectric;
        this.distance = this.calculateDistance(scale);
    }

    public Station[] getStations() {
        return this.stations;
    }

    public LineTypeEnum getLineType() {
        return this.lineType;
    }

    public boolean isElectric() {
        return this.isElectric;
    }

    private double calculateDistance(double scale) {
        int x1 = this.stations[0].getX();
        int y1 = this.stations[0].getY();
        int x2 = this.stations[1].getX();
        int y2 = this.stations[1].getY();
        return Math.sqrt(Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2)) * scale;
    }

    public double getDistance() {
        return this.distance;
    }

    @Override
    public boolean equals(Object other) {
        if (other == null || this.getClass() != other.getClass()) return false;
        RailwayLine otherRailwayLine = (RailwayLine) other;
        Station[] otherStations = otherRailwayLine.getStations();
        return ((otherStations[0] == this.stations[0] && otherStations[1] == this.stations[1]) || (otherStations[0] == this.stations[1] && otherStations[1] == this.stations[0]));
    }

    @Override
    public int compareTo(RailwayLine other) {
        if(other == null) {
            return 1;
        }
        if(!this.isElectric() && other.isElectric()) {
            return -1;
        } else if(this.isElectric() && !other.isElectric()) {
            return 1;
        } else {
            if(this.getLineType() == LineTypeEnum.SINGLE && other.getLineType() == LineTypeEnum.DOUBLE) {
                return -1;
            } else if(this.getLineType() == LineTypeEnum.DOUBLE && other.getLineType() == LineTypeEnum.SINGLE) {
                return 1;
            } else {
                return 0;
            }
        }
    }
}
