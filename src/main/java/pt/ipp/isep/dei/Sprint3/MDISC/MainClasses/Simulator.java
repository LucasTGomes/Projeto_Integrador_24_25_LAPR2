package pt.ipp.isep.dei.Sprint3.MDISC.MainClasses;

import pt.ipp.isep.dei.Sprint3.MDISC.Enum.StationTypeEnum;
import pt.ipp.isep.dei.Sprint3.MDISC.US013.Matrix;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * The Simulator class manages a railway network simulation, including stations and connecting lines.
 * It provides functionality to analyze connectivity and properties of the railway network.
 */
public class Simulator {
    private List<Station> stations;
    private List<RailwayLine> lines;

    /**
     * Constructs a new Simulator with empty lists of stations and railway lines.
     */
    public Simulator() {
        this.stations = new ArrayList<>();
        this.lines = new ArrayList<>();
    }

    // Getters

    /**
     * Gets all railway lines in the simulator.
     *
     * @return list of railway lines
     */
    public List<RailwayLine> getRailwayLines() {
        return lines;
    }

    /**
     * Gets all stations in the simulator.
     *
     * @return list of stations
     */
    public List<Station> getStations() {
        return stations;
    }

    // Add

    /**
     * Adds a station to the simulator.
     *
     * @param station the station to add
     * @return true if the station was added, false if a station with the same name and type exists
     */
    private boolean addStation(Station station) {
        // Check for duplicate station (same name and type)
        if (stations.stream().anyMatch(s -> s.getName().equals(station.getName()) && s.getType() == station.getType())) {
            return false;
        }
        stations.add(station);
        return true;
    }

    public int getStationIndexByName(String stationName) {
        for (int i = 0; i < stations.size(); i++) {
            if (stations.get(i).getName().equals(stationName)) {
                return i;
            }
        }
        return -1; // não encontrada
    }

    /**
     * Adds a railway line to the simulator.
     *
     * @param line the railway line to add
     */
    public void addRailwayLine(RailwayLine line) {
        lines.add(line);
    }

    // Station

    /**
     * Creates and adds a new station to the simulator.
     *
     * @param stationName name of the station to create
     * @param stationType type of the station
     * @return true if station was successfully created and added, false otherwise
     */
    public boolean createStation(String stationName, StationTypeEnum stationType) {
        if (stationName != null && !stationName.isBlank()) {
            Station station = new Station(stationName, stationType);
            return addStation(station);
        }
        return false;
    }

    /**
     * Finds a station by its name and type.
     *
     * @param stationName name of the station to find
     * @param stationType type of the station to find
     * @return the found station, or null if not found
     */
    public Station getStation(String stationName, StationTypeEnum stationType) {
        return this.getStations().stream()
                .filter(station -> station.getName().equals(stationName) && station.getType() == stationType)
                .findFirst()
                .orElse(null);
    }

    // Mathematics

    /**
     * Generates an adjacency matrix representing connections between stations.
     *
     * @param isElectric if true, only includes electrified lines in the matrix
     * @return Matrix object representing station connections
     */
    public Matrix getAdjancencyMatrix(boolean isElectric) {
        int[][] resultMatrix = new int[this.stations.size()][this.stations.size()];
        for(RailwayLine line : lines) {
            if(!isElectric || line.isElectrified()) {
                for(int i = 0; i < stations.size(); i++) {
                    if(this.stations.get(i).getName().equals(line.getFromStation().getName())) {
                        for(int j = 0; j < stations.size(); j++) {
                            if(this.stations.get(j).getName().equals(line.getToStation().getName())) {
                                resultMatrix[i][j] = 1;
                                resultMatrix[j][i] = 1;
                            }
                        }
                    }
                }
            }
        }
        return new Matrix(resultMatrix);
    }

    /**
     * Gets indexes of stations that are connected by electrified lines.
     *
     * @return array of station indexes connected by electrified lines
     */
    public int[] getElectricLinesIndexes() {
        List<Integer> indexes = new ArrayList<>();
        for(RailwayLine line : lines) {
            if(line.isElectrified()) {
                for (int i = 0; i < stations.size(); i++) {
                    if(this.stations.get(i).getName().equals(line.getFromStation().getName()) || this.stations.get(i).getName().equals(line.getToStation().getName())) {
                        if (!indexes.contains(i)) {
                            indexes.add(i);
                        }
                    }
                }
            }
        }
        return indexes.stream().mapToInt(Integer::intValue).toArray();
    }

    /**
     * Generates an adjacency matrix for only electrified connections between stations.
     *
     * @return Matrix object representing electrified station connections
     */
    public Matrix getEletricAdjancencyMatrix() {
        int[] electricIndexes = getElectricLinesIndexes();
        int[][] resultMatrix = new int[electricIndexes.length][electricIndexes.length];
        for(RailwayLine line : lines) {
            if(line.isElectrified()) {
                for(int i = 0; i < electricIndexes.length; i++) {
                    if(this.stations.get(electricIndexes[i]).getName().equals(line.getFromStation().getName())) {
                        for(int j = 0; j < electricIndexes.length; j++) {
                            if(this.stations.get(electricIndexes[j]).getName().equals(line.getToStation().getName())) {
                                resultMatrix[i][j] = 1;
                                resultMatrix[j][i] = 1;
                            }
                        }
                    }
                }
            }
        }
        return new Matrix(resultMatrix);
    }

    /**
     * Gets indexes of stations matching the specified types.
     *
     * @param chosenStationTypes list of station types to include
     * @return list of station indexes matching the types
     */
    public List<Integer> getIndexesOfChosenStations(List<StationTypeEnum> chosenStationTypes) {
        List<Integer> indexes = new ArrayList<>();
        for(int i = 0; i < this.stations.size(); i++) {
            for(StationTypeEnum stationType : chosenStationTypes) {
                if(stationType == this.stations.get(i).getType()) {
                    indexes.add(i);
                }
            }
        }
        return indexes;
    }

    /**
     * Verifies if a train can travel between all stations of specified types.
     *
     * @param chosenStationTypes list of station types to check
     * @param isElectric whether to consider only electrified lines
     * @return true if all stations are reachable from each other, false otherwise
     */
    public boolean verifyIfTrainCanTravelToStations(List<StationTypeEnum> chosenStationTypes, boolean isElectric) {
        Matrix adjacencyMatrix = this.getAdjancencyMatrix(isElectric);
        Matrix transitiveClosure = adjacencyMatrix.calculateTransitiveClosure();
        int[][] transitiveClosureMatrix = transitiveClosure.getMatrix();
        boolean result = true;
        List<Integer> chosenStationIndexes = getIndexesOfChosenStations(chosenStationTypes);
        for(int i = 0; i < chosenStationIndexes.size() - 1 && result; i++) {
            for(int j = i + 1; j < chosenStationIndexes.size() && result; j++) {
                if(transitiveClosureMatrix[chosenStationIndexes.get(i)][chosenStationIndexes.get(j)] == 0) {
                    result = false;
                }
            }
        }
        return result;
    }

    public double[][] getWeightedAdjacencyMatrix(boolean isElectric) {
        int n = stations.size();
        double[][] matrix = new double[n][n];

        for (double[] row : matrix) {
            Arrays.fill(row, Double.POSITIVE_INFINITY);
        }

        for (RailwayLine line : lines) {
            if (!isElectric || line.isElectrified()) {
                int fromIndex = getStationIndexByName(line.getFromStation().getName());
                int toIndex = getStationIndexByName(line.getToStation().getName());
                double weight = line.getDistance();

                matrix[fromIndex][toIndex] = weight;
                matrix[toIndex][fromIndex] = weight;
            }
        }
        return matrix;
    }
}