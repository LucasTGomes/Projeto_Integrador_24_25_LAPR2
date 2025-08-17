package pt.ipp.isep.dei.Sprint3.controller;

import pt.ipp.isep.dei.Sprint3.ui.gui.controller.SimulatorController;
import pt.ipp.isep.dei.Sprint3.domain.*;
import pt.ipp.isep.dei.Sprint3.domain.constants.*;

import java.util.List;

/**
 * Controller for building stations in the railway simulator.
 */
public class BuildStationController {
    private SimulatorController simulatorController;
    private StationTypeEnum stationType;

    /**
     * Constructs a BuildStationController with the given scenario.
     */
    public BuildStationController(SimulatorController simulatorController) {
        this.simulatorController = simulatorController;
    }

    /**
     * Gets the current simulator.
     * @return the current simulator
     */
    public Simulator getCurrentSimulator() {
        return simulatorController.getCurrentSimulator();
    }

    /**
     * Checks if the specified location is available for building a station.
     *
     * @param x the x-coordinate
     * @param y the y-coordinate
     * @return true if the location is available, false otherwise
     * @throws IllegalStateException if the simulator is not initialized
     */
    public boolean checksIfLocationIsAvailable(int x, int y) {
        Simulator currentSimulator = getCurrentSimulator();
        return currentSimulator.isLocationAvailable(x, y);
    }

    /**
     * Retrieves the station type based on the provided type name.
     *
     * @param typeName the name of the station type
     * @return the StationTypeEnum value
     * @throws IllegalArgumentException if the type name is invalid
     */
    public StationTypeEnum getStationType(String typeName) {
        try {
            stationType = StationTypeEnum.valueOf(typeName.toUpperCase());
            return stationType;
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid station type: " + typeName);
        }
    }

    /**
     * Stores the station type.
     *
     * @param type the station type to store
     */
    public void keepStationType(StationTypeEnum type) {
        this.stationType = type;
    }

    /**
     * Generates a station name based on the nearest city to the given coordinates.
     *
     * @param x the x-coordinate
     * @param y the y-coordinate
     * @return the proposed station name
     */
    public String getStationName(int x, int y) {
        Simulator currentSimulator = simulatorController.getCurrentSimulator();
        City nearestCity = currentSimulator.getNearestCity(x, y);
        String typeName = stationType != null ? stationType.getName() : "Station";
        String baseName = nearestCity != null ? nearestCity.getName() + " " + typeName : typeName;
        int counter = 1;

        for (Station existingStation : currentSimulator.getStations()) {
            String existingName = existingStation.getName();
            if (existingName.equals(baseName)) {
                counter++;
            } else if (existingName.startsWith(baseName + " ")) {
                try {
                    int existingCounter = Integer.parseInt(existingName.substring(baseName.length() + 1));
                    counter = Math.max(counter, existingCounter + 1);
                } catch (NumberFormatException e) {
                    // Ignore if the suffix isn't a number
                }
            }
        }

        return counter == 1 ? baseName : baseName + " " + counter;
    }

    /**
     * Checks if the simulator has sufficient budget to build the station.
     *
     * @return true if budget is sufficient, false otherwise
     */
    public boolean hasSufficientBudget() {
        Simulator currentSimulator = simulatorController.getCurrentSimulator();
        if (stationType == null) {
            return false;
        }
        return currentSimulator.getCurrentBudget() >= stationType.getCost();
    }

    /**
     * Initiates building a station with the specified parameters.
     *
     * @param name   the station name
     * @param x      the x-coordinate
     * @param y      the y-coordinate
     * @param type   the station type
     * @param center the station center (for Station type)
     * @throws IllegalArgumentException if parameters are invalid or budget is insufficient
     */
    public void buildStation(String name, int x, int y, StationTypeEnum type, StationCenterEnum center) {
        Simulator currentSimulator = simulatorController.getCurrentSimulator();
        if (!checksIfLocationIsAvailable(x, y)) {
            throw new IllegalArgumentException("Location (" + x + ", " + y + ") is not available");
        }
        if (!hasSufficientBudget()) {
            throw new IllegalArgumentException("Insufficient budget to build " + type.getName());
        }
        currentSimulator.createStation(name, x, y, type, center);
    }
}
