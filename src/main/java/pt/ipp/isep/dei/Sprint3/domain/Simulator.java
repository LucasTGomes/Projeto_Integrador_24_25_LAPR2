package pt.ipp.isep.dei.Sprint3.domain;

import pt.ipp.isep.dei.Sprint3.domain.constants.*;
import pt.ipp.isep.dei.Sprint3.repository.MapRepository;
import pt.ipp.isep.dei.Sprint3.repository.Repositories;
import pt.ipp.isep.dei.Sprint3.utils.OrderedList;

import java.io.*;
import java.util.*;

/**
 * The Simulator class manages the core simulation of the railway system, including budget management, station and train operations, and route planning.
 * It maintains the current state of the simulation including all entities and their interactions.
 */
public class Simulator implements Serializable {
    private final static long serialVersionUID = 1L;
    private static final String[] MONTHS = new String[]{"January", "February", "March", "April", "May", "June", "July", "August", "September", "October", "November", "December"};
    private static final int MAINTENANCE_COST_PER_KM = 7;
    private static final int[] SPEED_VALUES = new int[]{1, 3, 6, 12, 60};
    private static final int DEFAULT_SPEED = 6;
    private String mapName;
    private String scenarioName;
    private Grid grid;
    private double currentBudget;
    private final TrainList ownedTrains;
    private final List<Route> routes;
    private List<RailwayLine> railwayLines;
    private IntMatrix transitiveClosure;
    private IntMatrix electricTransitiveClosure;
    private int currentYear;
    private int currentMonth;
    private int nextRouteNumber;
    private String simulatorId;
    private int simulatorSpeed;
    private double yearRevenue;
    private List<Object> yearResults;

    /**
     * Constructs a new Simulator with the specified map, scenario, starting budget, and grid.
     *
     * @param map the map containing geographical information and elements
     * @param scenario the scenario defining simulation parameters and constraints
     * @throws IllegalArgumentException if map or scenario is null, or if startingBudget is not positive
     */
    public Simulator(Map map, Scenario scenario) {
        if (map == null) {
            throw new IllegalArgumentException("Map cannot be null");
        }
        this.mapName = map.getName();
        this.scenarioName = scenario.getName();
        this.currentYear = scenario.getStartYear();
        this.currentMonth = 0;
        this.currentBudget = scenario.getStartBudget();
        this.grid = map.getCells();
        this.ownedTrains = new TrainList();
        this.grid = map.getCells().cloneGridAndElements(scenario);
        this.routes = new ArrayList<>();
        this.railwayLines = new ArrayList<>();
        this.nextRouteNumber = 1;
        this.simulatorSpeed = DEFAULT_SPEED;
        this.yearResults = new ArrayList<>();
        this.yearResults.add(null);
        this.yearResults.add(null);
        this.yearResults.add(null);
    }

    public static int[] getSpeedValues() {
        return SPEED_VALUES;
    }

    public Grid getGrid() {
        return this.grid;
    }

    public int getCurrentYear() {
        return this.currentYear;
    }

    public String getCurrentMonth() {
        return Simulator.MONTHS[this.currentMonth];
    }

    public List<LocomotiveEnum> getAvailableLocomotives() {
        List<LocomotiveEnum> original = this.getScenarioByName().getAvailableLocomotives();
        List<LocomotiveEnum> available = new ArrayList<>();
        for (LocomotiveEnum locomotive : original) {
            if (locomotive.getStartYear() <= this.currentYear && locomotive.getEndYear() >= this.currentYear) {
                available.add(locomotive);
            }
        }
        return available;
    }

    public LocomotiveEnum getLocomotiveByName(String name) {
        return this.getScenarioByName().getLocomotiveByName(name);
    }

    private Map getMapByName() {
        Repositories repositories = Repositories.getInstance();
        MapRepository mapRepository = repositories.getMapRepository();
        Optional<Map> mapOptional = mapRepository.getMapByName(this.getMapName());
        if (mapOptional.isPresent()) {
            return mapOptional.get();
        }

        Map map = Map.loadMap(this.getMapName());
        if (map != null) {
            return map;
        }

        return mapRepository.getMapByName(this.getMapName()).get();
    }

    private Scenario getScenarioByName() {
        Map map = this.getMapByName();
        return map.getScenarioByName(this.scenarioName);
    }

    public List<Station> getStations() {
        List<Station> stations = new ArrayList<>();
        for(int i = 0; i < grid.getSizeX(); i++) {
            for(int j = 0; j < grid.getSizeY(); j++) {
                if(grid.get(i, j) instanceof Station) {
                    stations.add((Station) grid.get(i, j));
                }
            }
        }
        return stations;
    }

    public List<Station> getStationsExceptStation(Station excludedStation) {
        List<Station> stations = this.getStations();
        stations.remove(excludedStation);
        return stations;
    }

    private IntMatrix calculateStationsAdjacencyMatrix(boolean isElectric) {
        List<Station> stations = this.getStations();
        IntMatrix matrix = new IntMatrix(stations.size(), stations.size());
        for(int i = 0; i < stations.size(); i++) {
            matrix.setEntry(i, i, 1);
        }
        for(RailwayLine line : railwayLines) {
            Station[] lineStations = line.getStations();
            int row = stations.indexOf(lineStations[0]);
            int col = stations.indexOf(lineStations[1]);
            int value = (!isElectric || line.isElectric()) ? 1 : 0;
            matrix.setEntry(row, col, value);
            matrix.setEntry(col, row, value);
        }
        return matrix;
    }

    public void calculateStationsTransitiveClosure() {
        this.transitiveClosure = this.calculateStationsAdjacencyMatrix(false).calculateTransitiveClosure();
    }

    public void calculateStationsElectricTransitiveClosure() {
        this.electricTransitiveClosure = this.calculateStationsAdjacencyMatrix(true).calculateTransitiveClosure();
    }

    public boolean checkIfPathExists(Station station1, Station station2, boolean isElectricPath) {
        if(station1 == station2) {
            return false;
        }
        List<Station> stations = this.getStations();
        if(!stations.contains(station1) || !stations.contains(station2)) {
            return false;
        }
        int index1 = stations.indexOf(station1);
        int index2 = stations.indexOf(station2);
        IntMatrix transitiveClosure = (isElectricPath) ? this.electricTransitiveClosure : this.transitiveClosure;
        return (transitiveClosure.getEntry(index1, index2) == 1);
    }

    public List<RailwayLine> getBestPath(Station startStation, Station endStation, boolean isElectricPath) {

        class Connection implements Comparable<Connection> {
            int vertexIndex;
            double weight;

            Connection(int vertexIndex, double weight) {
                this.vertexIndex = vertexIndex;
                this.weight = weight;
            }

            @Override
            public int compareTo(Connection other) {
                if(this.weight < other.weight) {
                    return -1;
                } else if(this.weight > other.weight) {
                    return 1;
                } else {
                    return 0;
                }
            }
        }

        if(!checkIfPathExists(startStation, endStation, isElectricPath)) {
            return null;
        }
        List<Station> stations = this.getStations();
        List<List<Connection>> verticesConnections = new ArrayList<>();
        HashMap<String, RailwayLine> stationsLinePair = new HashMap<>();
        for(int i = 0; i < stations.size(); i++) {
            verticesConnections.add(new ArrayList<>());
        }
        for(RailwayLine line : this.railwayLines) {
            Station[] lineStations = line.getStations();
            int firstStationIndex = stations.indexOf(lineStations[0]);
            int secondStationIndex = stations.indexOf(lineStations[1]);
            verticesConnections.get(firstStationIndex).add(new Connection(secondStationIndex, line.getDistance()));
            verticesConnections.get(secondStationIndex).add(new Connection(firstStationIndex, line.getDistance()));
            stationsLinePair.put(String.format("%s %s", firstStationIndex, secondStationIndex), line);
            stationsLinePair.put(String.format("%s %s", secondStationIndex, firstStationIndex), line);
        }
        double[] distances = new double[stations.size()];
        int[] previousStations = new int[stations.size()];
        for(int i = 0; i < stations.size(); i++) {
            distances[i] = -1;
            previousStations[i] = -1;
        }
        int startIndex = stations.indexOf(startStation);
        distances[startIndex] = 0;
        OrderedList<Connection> orderedList = new OrderedList<>();
        orderedList.add(new Connection(startIndex, 0));
        while(orderedList.size() > 0) {
            Connection currentConnection = orderedList.getAndRemoveNext();
            int currentVertexIndex = currentConnection.vertexIndex;
            for(Connection connection : verticesConnections.get(currentVertexIndex)) {
                int neighborVertexIndex = connection.vertexIndex;
                double connectionWeight = connection.weight;
                if(distances[neighborVertexIndex] == -1 || distances[currentVertexIndex] + connectionWeight < distances[neighborVertexIndex]) {
                    distances[neighborVertexIndex] = distances[currentVertexIndex] + connectionWeight;
                    previousStations[neighborVertexIndex] = currentVertexIndex;
                    orderedList.add(new Connection(neighborVertexIndex, distances[neighborVertexIndex]));
                }
            }
        }
        List<RailwayLine> path = new ArrayList<>();
        int currentStationIndex = stations.indexOf(endStation);
        while (previousStations[currentStationIndex] != -1) {
            int previousStationIndex = previousStations[currentStationIndex];
            RailwayLine line = stationsLinePair.get(String.format("%s %s", previousStationIndex, currentStationIndex));
            path.add(0, line);
            currentStationIndex = previousStationIndex;
        }
        return path;
    }

    /**
     * Checks if the specified coordinates are available for building a station.
     * A location is considered available if it's within map bounds and not occupied.
     *
     * @param x the x-coordinate (0-based, left to right)
     * @param y the y-coordinate (0-based, top to bottom)
     * @return true if the location is within bounds and unoccupied, false otherwise
     */
    public boolean isLocationAvailable(int x, int y) {
        Map map = this.getMapByName();
        if (x < 0 || y < 0 || x >= map.getSizeX() || y >= map.getSizeY() || grid.get(x, y) != null) {
            return false;
        }
        return true;
    }

    /**
     * Finds the nearest city to the specified coordinates using Manhattan distance.
     * Searches the entire map for the closest city based on grid distance.
     *
     * @param x the x-coordinate of the reference point
     * @param y the y-coordinate of the reference point
     * @return the nearest City object, or null if no cities exist on the map
     * @throws IllegalArgumentException if coordinates are outside map bounds
     */
    public City getNearestCity(int x, int y) {
        Map map = this.getMapByName();
        if (x < 0 || y < 0 || x >= map.getSizeX() || y >= map.getSizeY()) {
            throw new IllegalArgumentException("Invalid coordinates: (" + x + ", " + y + ")");
        }
        City nearestCity = null;
        int minDistance = Integer.MAX_VALUE;

        for (int row = 0; row < map.getSizeY(); row++) {
            for (int col = 0; col < map.getSizeX(); col++) {
                Element element = grid.get(row, col);
                if (element instanceof City) {
                    City city = (City) element;
                    int distance = Math.abs(col - x) + Math.abs(row - y);
                    if (distance < minDistance) {
                        minDistance = distance;
                        nearestCity = city;
                    }
                }
            }
        }
        return nearestCity;
    }

    /**
     * Gets the unique identifier for this simulator.
     *
     * @return the simulator's unique ID
     */
    public String getSimulatorId() {
        return simulatorId;
    }
    /**
     * Sets the unique identifier for this simulator.
     *
     * @param simulatorId the unique ID to set
     * @throws IllegalArgumentException if the ID is null or blank
     */
    public void setSimulatorId(String simulatorId) {
        if (simulatorId == null || simulatorId.isBlank()) {
            throw new IllegalArgumentException("Simulator ID cannot be null or blank");
        }
        this.simulatorId = simulatorId;
    }

    public TrainList getTrainList() {
        return this.ownedTrains;
    }

    /**
     * Creates and places a new station at the specified location if possible.
     * Validates the location, name, and budget before creating the station.
     *
     * @param name the name of the new station (cannot be blank)
     * @param x the x-coordinate for the station
     * @param y the y-coordinate for the station
     * @param type the type of station to create
     * @param center the station's center configuration
     * @throws IllegalArgumentException if parameters are invalid, location is unavailable,
     *                                or insufficient funds are available
     */
    public void createStation(String name, int x, int y, StationTypeEnum type, StationCenterEnum center) {
        if (type == null) {
            throw new IllegalArgumentException("Station type cannot be null");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Station name cannot be null or blank");
        }
        if (!isLocationAvailable(x, y)) {
            throw new IllegalArgumentException("Location (" + x + ", " + y + ") is not available");
        }
        if (getCurrentBudget() < type.getCost()) {
            throw new IllegalArgumentException("Insufficient budget to build " + type.getName());
        }
        Station station = new Station(name, x, y, type, center, this);
        addStation(station);
    }

    /**
     * Adds a station if it's unique and budget allows.
     * Deducts station cost from budget if added.
     *
     * @param station station to add
     * @return true if added successfully, false if duplicate or insufficient funds
     */
    public boolean addStation(Station station) {
        if (validateStation(station)) {
            if (deductBalance(station.getBuildingCost())) {
                int posX = station.getX();
                int posY = station.getY();
                grid.add(posX, posY, station);
                this.calculateStationsTransitiveClosure();
                this.calculateStationsElectricTransitiveClosure();
                this.saveSimulator();
                return true;
            }
        }
        return false;
    }

    /**
     * Checks if station already exists in collection.
     *
     * @param newStation station to check
     * @return true if station is unique, false if duplicate exists
     */
    private boolean validateStation(Station newStation) {
        int posX = newStation.getX();
        int posY = newStation.getY();
        if(grid.get(posY, posX) != null) {
            return false;
        }
        for (Station station : this.getStations()) {
            if (station.equals(newStation)) {
                return false;
            }
        }
        return true;
    }

    /**
     * Purchases a locomotive and creates a new train with the specified name.
     * The purchase is only completed if funds are sufficient and the train name is unique.
     *
     * @param locomotive the type of locomotive to purchase
     * @param trainName the name for the new train
     * @return true if the purchase was successful, false otherwise
     */
    public boolean buyLocomotive(LocomotiveEnum locomotive, String trainName) {
        Train train = new Train(locomotive, trainName);
        return addTrain(locomotive, train);
    }

    /**
     * Validates if a train is unique in the owned trains list.
     *
     * @param newTrain the train to validate
     * @return true if the train is unique, false otherwise
     */
    private boolean validateTrain(Train newTrain) {
        for (Train train : ownedTrains.toList()) {
            if(train.equals(newTrain)) {
                return false;
            }
        }
        return true;
    }

    /**
     * Adds a train to the owned trains list if valid and budget allows.
     *
     * @param locomotive the locomotive type
     * @param train      the train to add
     * @return true if added successfully, false otherwise
     */
    private boolean addTrain(LocomotiveEnum locomotive, Train train) {
        if (validateTrain(train)) {
            double locomotivePrice = locomotive.getPrice();
            if (deductBalance(locomotivePrice)) {
                ownedTrains.add(train);
                this.saveSimulator();
                return true;
            }
        }
        return false;
    }

    public RailwayLine getRailwayLine(Station station1, Station station2) {
        for(RailwayLine line : railwayLines) {
            Station[] lineStations = line.getStations();
            if((lineStations[0].equals(station1) && lineStations[1].equals(station2)) || (lineStations[0].equals(station2) && lineStations[1].equals(station1))) {
                return line;
            }
        }
        return null;
    }

    /**
     * Checks if a route with the given stations already exists.
     *
     * @param stations the list of stations
     * @return true if the route exists, false otherwise
     */
    private boolean routeExists(List<Station> stations) {
        for (Route route : routes) {
            List<Station> routeStations = route.getStations();
            if (routeStations.size() == stations.size()) {
                boolean hasStations = true;
                for (Station station : stations) {
                    if (!routeStations.contains(station)) {
                        hasStations = false;
                        break;
                    }
                }
                if (hasStations) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Retrieves an existing route with the given stations.
     *
     * @param stations the list of stations
     * @return the existing route, or null if none found
     */
    private Route getRoute(List<Station> stations) {
        for (Route route : routes) {
            List<Station> routeStations = route.getStations();
            if (routeStations.size() == stations.size()) {
                boolean hasStations = true;
                for (Station station : stations) {
                    if (!routeStations.contains(station)) {
                        hasStations = false;
                        break;
                    }
                }
                if (hasStations) {
                    return route;
                }
            }
        }
        return null;
    }

    /**
     * Adds a new route to the routes list.
     *
     * @param route the route to add
     * @return true if added successfully
     */
    private boolean addRoute(Route route) {
        if(route == null) {
            return false;
        }
        try {
            this.routes.add(route);
            return true;
        } catch(Exception e) {
            return false;
        }
    }

    private boolean addRailwayLine(RailwayLine line) {
        if(line == null) {
            return false;
        }
        try {
            this.railwayLines.add(line);
            this.calculateStationsTransitiveClosure();
            this.calculateStationsElectricTransitiveClosure();
            this.saveSimulator();
            return true;
        } catch(Exception e) {
            return false;
        }
    }

    private boolean removeRailwayLine(RailwayLine line) {
        try {
            return this.railwayLines.remove(line);
        } catch(Exception e) {
            return false;
        }
    }

    private boolean validateRailwayLine(RailwayLine newLine) {
        Station[] lineStations = newLine.getStations();
        RailwayLine existingLine = this.getRailwayLine(lineStations[0], lineStations[1]);
        if(existingLine != null) {
            if(newLine.compareTo(existingLine) > 0) {
                return this.removeRailwayLine(existingLine);
            } else {
                return false;
            }
        } else {
            return true;
        }
    }

    public boolean createRailwayLine(Station station1, Station station2, LineTypeEnum lineType, boolean isElectric) {
        Map map = this.getMapByName();
        float mapScale = map.getScale();
        RailwayLine newLine = new RailwayLine(station1, station2, lineType, isElectric, mapScale);
        if(validateRailwayLine(newLine)) {
            return this.addRailwayLine(newLine);
        } else {
            return false;
        }
    }

    /**
     * Creates a new route or returns an existing one.
     *
     * @param stations the list of stations
     * @return the created or existing route, or null if creation fails
     */
    public Route createRoute(List<Station> stations) {
        if (routeExists(stations)) {
            return getRoute(stations);
        }
        Route route = new Route(nextRouteNumber, stations);
        if (addRoute(route)) {
            nextRouteNumber++;
            return route;
        }
        return null;
    }

    // Methods used to buy items

    /**
     * Gets the current budget of the simulator
     *
     * @return currentBudget the budget that the player has at that point
     */
    public double getCurrentBudget() {
        return currentBudget;
    }

    /**
     * Sets the current budget of the simulator.
     *
     * @param budget the new budget value
     * @throws IllegalArgumentException if the budget is negative
     */
    public void setCurrentBudget(double budget) {
        if (budget < 0) {
            throw new IllegalArgumentException("Budget cannot be negative");
        }
        this.currentBudget = budget;
    }

    public boolean increaseBalance(double amount) {
        if(amount > 0) {
            this.currentBudget += amount;
            this.yearRevenue += amount;
            return true;
        } else {
            return false;
        }
    }

    /**
     * Deducts the specified amount from the current budget.
     *
     * @param price the amount to deduct
     * @return true if deduction was successful, false if insufficient funds
     */
    public boolean deductBalance(double price) {
        if (currentBudget >= price) {
            setCurrentBudget(currentBudget -= price);
            return true;
        }
        return false;
    }

    // Get Map and Scenario

    /**
     * Gets the map name.
     *
     * @return the map name
     */
    public String getMapName() {
        return this.mapName;
    }

    /**
     * Sets the map name.
     *
     * @param mapName the map name to set
     */
    public void setMapName(String mapName) {
        if (mapName == null || mapName.isBlank()) {
            throw new IllegalArgumentException("Map name cannot be null or blank");
        }
        this.mapName = mapName;
    }

    /**
     * Gets the scenario name.
     *
     * @return the scenario name
     */
    public String getScenarioName() {
        return this.scenarioName;
    }

    public List<CargoGenerator> getCargoGenerators() {
        return this.grid.getCargoGenerators();
    }

    /**
     * Sets the scenario name.
     *
     * @param scenarioName the scenario name to set
     */
    public void setScenarioName(String scenarioName) {
        if (scenarioName == null || scenarioName.isBlank()) {
            throw new IllegalArgumentException("Scenario name cannot be null or blank");
        }
        this.scenarioName = scenarioName;
    }

    public int getSimulatorSpeed() {
        return this.simulatorSpeed;
    }

    public void setSimulatorSpeed(int simulatorSpeed) {
        this.simulatorSpeed = simulatorSpeed;
    }

    public int getSpeedValueIndex(int speed) {
        for(int i = 0; i < SPEED_VALUES.length; i++) {
            if(speed == SPEED_VALUES[i]) {
                return i;
            }
        }
        return -1;
    }

    public void updateDemand() {
        List<Station> stations = this.getStations();
        for(Station station : stations) {
            station.updateDemand();
        }
    }

    public void generateCargo() {
        List<CargoGenerator> cargoGenerators = this.getCargoGenerators();
        for(CargoGenerator cargoGenerator : cargoGenerators) {
            cargoGenerator.generateSupply();
            if(cargoGenerator instanceof Port) {
                Port port = (Port) cargoGenerator;
                port.generateImports();
            }
        }
    }

    private double totalRailwayLinesDistance() {
        Map map = this.getMapByName();
        int mapScale = map.getScale();
        double totalDistance = 0;
        for(RailwayLine line : this.railwayLines) {
            totalDistance += line.getDistance();
        }
        return totalDistance * mapScale;
    }

    private double totalFuelCost() {
        double totalFuelCost = 0;
        for(Train train : this.ownedTrains.toList()) {
            totalFuelCost += train.getLocomotive().getFuelCost();
        }
        return totalFuelCost;
    }

    private double totalTrainMaintenanceCost() {
        double totalMaintenanceCost = 0;
        for(Train train : this.ownedTrains.toList()) {
            totalMaintenanceCost += train.getLocomotive().getMaintenanceCost();
        }
        return totalMaintenanceCost;
    }

    private List<Double> calculateCosts() {
        double trackMaintenanceCost = this.totalRailwayLinesDistance() * MAINTENANCE_COST_PER_KM;
        double fuelCost = this.totalFuelCost();
        double trainMaintenanceCost = this.totalTrainMaintenanceCost();
        List<Double> costs = new ArrayList<>(Arrays.asList(trackMaintenanceCost, fuelCost, trainMaintenanceCost));
        for(Double cost : costs) {
            this.deductBalance(cost);
        }
        return costs;
    }

    private List<String> getNewAvailableLocomotiveNames() {
        List<String> newLocomotiveNames = new ArrayList<>();
        List<LocomotiveEnum> availableLocomotives = this.getAvailableLocomotives();
        for(LocomotiveEnum locomotive : availableLocomotives) {
            if(locomotive.getStartYear() == this.currentYear) {
                newLocomotiveNames.add(locomotive.getType());
            }
        }
        return newLocomotiveNames;
    }

    public void nextYear() {
        this.currentYear++;
        this.currentMonth = 0;
        this.updateDemand();
        this.generateCargo();
        this.yearResults.add(0, this.calculateCosts());
        this.yearResults.add(2, this.getNewAvailableLocomotiveNames());
        this.yearRevenue = 0;
    }

    public void moveTrains() {
        for(Train train : ownedTrains.toList()) {
            train.move(this);
        }
    }

    public List<Object> nextMonth() {
        boolean isNewYear = false;
        this.currentMonth++;
        if(currentMonth > 11) {
            this.nextYear();
            isNewYear = true;
        }
        this.moveTrains();
        if(isNewYear) {
            this.yearResults.add(1, this.yearRevenue);
            List<Object> result = this.yearResults;
            this.yearResults = new ArrayList<>();
            this.yearResults.add(null);
            this.yearResults.add(null);
            this.yearResults.add(null);
            this.saveSimulator();
            return result;
        } else {
            this.saveSimulator();
            return null;
        }
    }

    public void saveSimulator() {

        // Sanitize names to avoid invalid file path characters
        String safeMapName = getMapName().replaceAll("[/\\\\:*?\"<>|]", "_");
        String safeScenarioName = getScenarioName().replaceAll("[/\\\\:*?\"<>|]", "_");
        String safeSimulatorId = simulatorId.replaceAll("[/\\\\:*?\"<>|]", "_");

        // Define the directory and file path
        String dirPath = "simulators/" + safeMapName + "/" + safeScenarioName;
        File simulatorsDir = new File(dirPath);

        // Create directory if it doesn't exist
        if (!simulatorsDir.exists()) {
            boolean created = simulatorsDir.mkdirs();
            if (!created) {
                System.err.println("Failed to create directory: " + dirPath);
                return;
            }
        }

        // Construct file path
        String fileName = dirPath + "/" + safeSimulatorId + ".ser";
        File file = new File(fileName);

        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(file))) {
            oos.writeObject(this);
            if (file.exists()) {
            } else {
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static Simulator loadSimulator(String mapName, String scenarioName, String simulatorId) throws IOException, ClassNotFoundException {
        String safeMapName = mapName.replaceAll("[/\\\\:*?\"<>|]", "_");
        String safeScenarioName = scenarioName.replaceAll("[/\\\\:*?\"<>|]", "_");
        String safeSimulatorId = simulatorId.replaceAll("[/\\\\:*?\"<>|]", "_");
        String fileName = "simulators/" + safeMapName + "/" + safeScenarioName + "/" + safeSimulatorId + ".ser";
        File file = new File(fileName);
        if (!file.exists()) {
            return null;
        }
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            return (Simulator) ois.readObject();
        }
    }
}
