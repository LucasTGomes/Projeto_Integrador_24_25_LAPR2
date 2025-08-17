package pt.ipp.isep.dei.Sprint3.domain;

import pt.ipp.isep.dei.Sprint3.domain.constants.CargoType;
import pt.ipp.isep.dei.Sprint3.domain.constants.FuelType;
import pt.ipp.isep.dei.Sprint3.domain.constants.LocomotiveEnum;

import java.io.Serializable;
import java.util.List;

public class Train implements Comparable<Train>, Serializable {
    private static final long serialVersionUID = 1L;
    private final LocomotiveEnum locomotive;
    private final String trainName;
    private CargoList carriages;
    private Route route;
    private Station previousRouteStation;
    private Station nextRouteStation;
    private Station currentStation;
    private List<RailwayLine> currentPath;
    private RailwayLine currentLine;
    private double distanceMovedToNextStation;
    private double distanceMovedInLine;

    public Train(LocomotiveEnum locomotive, String trainName) {
        if(locomotive == null) {
            throw new NullPointerException("Locomotive cannot be null");
        }
        if(trainName == null) {
            throw new NullPointerException("Train name cannot be null");
        } else if(trainName.isBlank()) {
            throw new IllegalArgumentException("Train name cannot be blank");
        }
        this.locomotive = locomotive;
        this.carriages = new CargoList();
        this.trainName = trainName;
        this.route = null;
        this.previousRouteStation = null;
        this.nextRouteStation = null;
        this.currentStation = null;
        this.distanceMovedInLine = 0;
    }

    public void TEMPORARIOaddCargo(CargoType cargoType, int frequency) {
        this.carriages.add(cargoType, frequency);
    }

    public String getName() {
        return this.trainName;
    }

    public CargoList getCarriages() {
        return this.carriages;
    }

    public LocomotiveEnum getLocomotive() {
        return this.locomotive;
    }

    public boolean isElectric() {
        return this.locomotive.isElectric();
    }

    public double getDistanceMovedToNextStation() {
        return this.distanceMovedToNextStation;
    }

    public boolean assignRoute(Route route) {
        if(route == null) {
            return false;
        }
        this.route = route;
        return true;
    }

    private double getPathDistance() {
        double totalDistance = 0;
        for(RailwayLine line : this.currentPath) {
            totalDistance += line.getDistance();
        }
        return totalDistance;
    }

    private Station getNextRouteStation(Simulator simulator) {
        Station result = this.route.getNextStation(this.nextRouteStation);
        this.currentPath = simulator.getBestPath(this.nextRouteStation, result, this.isElectric());
        return result;
    }

    private void startTrain(Simulator simulator) {
        this.nextRouteStation = this.route.getStations().get(0);
        this.nextRouteStation = this.getNextRouteStation(simulator);
        this.currentLine = this.currentPath.get(0);
    }

    private double calculateDistanceMoved() {
        double cargoEffect = 0;
        for(int i = 0; i < this.carriages.cargoSize() && cargoEffect < 0.3; i++) {
            cargoEffect += 0.05;
        }
        double railwayLineEffect = this.currentLine.getLineType().getSpeedEffect();
        return ((this.locomotive.getTopSpeed() * railwayLineEffect) * (1 - cargoEffect));
    }

    private void sellCargo(Simulator simulator) {
        this.nextRouteStation.buyCargo(this, simulator);
        this.carriages.emptyCargo();
    }

    private void collectCargo() {
        this.carriages.increase(this.nextRouteStation.transferCargo());
    }

    private RailwayLine getNextLine(Simulator simulator) {
        this.distanceMovedInLine = 0;
        int currentLineIndex = this.currentPath.indexOf(this.currentLine);
        if(currentLineIndex == this.currentPath.size() - 1) {
            // Arrived at Route Station
            this.sellCargo(simulator);
            this.collectCargo();
            this.nextRouteStation = getNextRouteStation(simulator);
            return this.currentPath.get(0);
        } else {
            return this.currentPath.get(currentLineIndex + 1);
        }
    }

    public void move(Simulator simulator) {
        if(this.route != null) {
            if(this.currentPath == null) {
                this.startTrain(simulator);
            }
            double lineDistance = this.currentLine.getDistance();
            this.distanceMovedInLine += this.calculateDistanceMoved();
            if(this.distanceMovedInLine >= lineDistance) {
                this.currentLine = this.getNextLine(simulator);
                if(this.distanceMovedInLine != 0) {
                    this.distanceMovedInLine -= lineDistance;
                }
            }
        }
    }

    @Override
    public boolean equals(Object other) {
        if (other == null || this.getClass() != other.getClass()) return false;
        Train otherTrain = (Train) other;
        return this.trainName.equals(otherTrain.trainName);
    }

    @Override
    public int compareTo(Train other) {
        return this.getName().compareTo(other.getName());
    }

    @Override
    public String toString() {
        return String.format("name: %s | cargo: %s", this.trainName, this.carriages);
    }
}
