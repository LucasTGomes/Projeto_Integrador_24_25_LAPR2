package pt.ipp.isep.dei.Sprint3.domain;

import pt.ipp.isep.dei.Sprint3.domain.constants.CargoModeEnum;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Route implements Serializable {

    public static class StationList implements Serializable {
        private static final long serialVersionUID = 1L;
        private List<Station> stations;

        public StationList() {
            this.stations = new ArrayList<Station>();
        }

        public StationList(List<Station> stations) {
            this.stations = stations;
        }

        public List<Station> getStations() {
            return this.stations;
        }

        public Station getNextStation(Station currentStation) {
            if(currentStation == null) {
                return this.stations.get(0);
            }
            if(this.stations.contains(currentStation)) {
                int currentStationIndex = this.stations.indexOf(currentStation);
                return (currentStationIndex < this.stations.size() - 1) ? this.stations.get(currentStationIndex + 1) : this.stations.get(0);
            } else {
                return this.stations.get(0);
            }
        }
    }

    private static final long serialVersionUID = 1L;
    private final StationList stations;
    private final int routeNumber;

    public Route(int routeNumber, List<Station> stations) {
        if(routeNumber < 1) {
            throw new IllegalArgumentException("Route number must be greater than 0");
        }
        if(stations == null) {
            throw new NullPointerException("Station list cannot be null");
        } else {
            for(Station station : stations) {
                if(station == null) {
                    throw new NullPointerException("Station cannot be null");
                }
            }
        }
        this.routeNumber = routeNumber;
        this.stations = new StationList(stations);
    }

    public List<Station> getStations() {
        return this.stations.getStations();
    }

    public Station getNextStation(Station currentStation) {
        return this.stations.getNextStation(currentStation);
    }

    @Override
    public boolean equals(Object other) {
        if (other == null || this.getClass() != other.getClass()) return false;
        Route otherRoute = (Route) other;
        return this.stations.equals(otherRoute.stations);
    }
}
