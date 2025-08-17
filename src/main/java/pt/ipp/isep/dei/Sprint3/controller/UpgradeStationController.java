package pt.ipp.isep.dei.Sprint3.controller;

import pt.ipp.isep.dei.Sprint3.ui.gui.controller.SimulatorController;
import pt.ipp.isep.dei.Sprint3.domain.*;
import pt.ipp.isep.dei.Sprint3.domain.constants.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Controller class for managing station upgrades in the railway simulator.
 * Handles building availability checks and addition of buildings to stations.
 */
public class UpgradeStationController {
    private SimulatorController simulatorController;
    private Station selectedStation;

    /**
     * Constructs an UpgradeStationController with no initial simulator.
     * The simulator is retrieved or set via other methods.
     */
    public UpgradeStationController(SimulatorController simulatorController) {
        this.simulatorController = simulatorController;
    }

    /**
     * Retrieves the current simulator from AppStatusPlayer.
     *
     * @return the current simulator, or null if not set in AppStatusPlayer
     */
    public Simulator getCurrentSimulator() {
        return simulatorController.getCurrentSimulator();
    }

    /**
     * Sets the selected station for upgrading.
     *
     * @param station the station to set for upgrade operations
     */
    public void setSelectedStation(Station station) {
        this.selectedStation = station;
    }

    /**
     * Gets the currently selected station.
     *
     * @return the selected station, or null if no station is selected
     */
    public Station getSelectedStation() {
        return selectedStation;
    }

    /**
     * Filters available buildings that can be added to the selected station based on year and prerequisites.
     * Excludes buildings already present and those replaced by newer available buildings.
     *
     * @param allBuildings list of all possible building types
     * @param currentBuildings list of buildings currently at the station
     * @param currentYear the current year in the simulation
     * @return list of available BuildingTypeEnum values
     */
    private List<BuildingTypeEnum> filterAvailableBuildings(List<BuildingTypeEnum> allBuildings, List<Building> currentBuildings, int currentYear) {
        List<BuildingTypeEnum> available = new ArrayList<>();
        for (BuildingTypeEnum building : allBuildings) {
            // Skip if building is already present at the station
            if (currentBuildings.stream().anyMatch(b -> b.getType() == building)) {
                continue;
            }
            // Check if the building is available based on the current year
            if (building.getAvailableYear() <= currentYear) {
                // If this building is replaced by another, skip it
                boolean isReplaced = allBuildings.stream()
                        .anyMatch(replacement -> replacement.getReplacesBuildings() == building
                                && replacement.getAvailableYear() <= currentYear);
                if (isReplaced) {
                    continue;
                }
                // Add the building (replacement or non-replacement) if it meets year criteria
                available.add(building);
            }
        }
        return available;
    }

    /**
     * Gets a list of available buildings that can be added to the selected station.
     *
     * @return list of available BuildingTypeEnum values
     * @throws IllegalStateException if no station is selected
     */
    public List<BuildingTypeEnum> getAvailableBuildingsToAdd() {
        if (selectedStation == null) {
            throw new IllegalStateException("No station selected.");
        }
        int currentYear = this.getCurrentSimulator().getCurrentYear();
        List<BuildingTypeEnum> allBuildings = Arrays.asList(BuildingTypeEnum.values());
        List<Building> currentBuildings = selectedStation.getExistingBuildings();
        return filterAvailableBuildings(allBuildings, currentBuildings, currentYear);
    }

    /**
     * Adds a building to the selected station if the budget allows and the building is available.
     * Deducts the building cost from the simulator's budget if successful.
     *
     * @param type the type of building to add
     * @return true if the building was added successfully, false otherwise
     * @throws IllegalStateException if no station is selected
     */
    public boolean addBuildingToSelectedStation(BuildingTypeEnum type) {
        if (selectedStation == null) {
            throw new IllegalStateException("No station selected.");
        }
        int currentYear = this.getCurrentSimulator().getCurrentYear();
        if (type.getAvailableYear() > currentYear) {
            System.out.println("This building is not available yet in " + currentYear + ".");
            return false;
        }
        if (this.getCurrentSimulator().deductBalance(type.getCost())) {
            return selectedStation.addBuilding(type);
        }
        return false;
    }
}
