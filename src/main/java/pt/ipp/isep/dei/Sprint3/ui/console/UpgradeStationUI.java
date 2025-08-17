package pt.ipp.isep.dei.Sprint3.ui.console;

import pt.ipp.isep.dei.Sprint3.ui.gui.controller.SimulatorController;
import pt.ipp.isep.dei.Sprint3.controller.UpgradeStationController;

import pt.ipp.isep.dei.Sprint3.domain.Station;
import pt.ipp.isep.dei.Sprint3.domain.constants.BuildingTypeEnum;
import pt.ipp.isep.dei.Sprint3.ui.console.utils.Utils;

import java.util.ArrayList;
import java.util.List;

public class UpgradeStationUI implements Runnable {
    private final UpgradeStationController controller;

    public UpgradeStationUI(SimulatorController simulatorController) {
        this.controller = new UpgradeStationController(simulatorController);
    }

    public UpgradeStationController getController() {
        return controller;
    }

    public void run() {
        System.out.println("\n\n--- UPGRADE STATION -----------------");
        requestData();
    }

    private void requestData() {
        requestStation();
        BuildingTypeEnum selectedBuilding = selectBuildingToAdd();
        addSelectedBuilding(selectedBuilding);
    }

    private void requestStation(){
        List<Station> stations = this.controller.getCurrentSimulator().getStations();
        if (stations.isEmpty()) {
            System.out.println("No stations available to upgrade!");
            return;
        }
        Station selectedStation = (Station) Utils.showAndSelectOne(stations, "Select a station to upgrade:");
        if (selectedStation == null) {
            System.out.println("Operation canceled.");
            return;
        }
        controller.setSelectedStation(selectedStation);
    }

    public BuildingTypeEnum selectBuildingToAdd() {
        List<BuildingTypeEnum> availableBuildings = controller.getAvailableBuildingsToAdd();

        if (availableBuildings.isEmpty()) {
            System.out.println("No buildings available to add to this station.");
            return null;
        }

        BuildingTypeEnum selectedBuilding = (BuildingTypeEnum) Utils.showAndSelectOne(availableBuildings, "Select a building to add:");
        if (selectedBuilding == null) {
            System.out.println("Operation canceled.");
            return null;
        }

        return selectedBuilding;
    }

    private boolean confirmData(BuildingTypeEnum selectedBuilding) {
        System.out.println("\n\n--- BUILDING DATA -----------------");
        System.out.printf("Name: %s\nCost: %.2f$\nAvailable Year: %d\n\n",
                selectedBuilding.getName(), selectedBuilding.getCost(), selectedBuilding.getAvailableYear());

        List<String> options = new ArrayList<>();
        options.add("Yes");
        int option = Utils.showAndSelectIndex(options, "Confirm station upgrade?");
        return option == 0;
    }

    public void addSelectedBuilding(BuildingTypeEnum selectedBuilding) {
        if (selectedBuilding == null) {
            return;
        }

        if (!confirmData(selectedBuilding)) {
            System.out.println("Station creation cancelled.");
            return;
        }
        boolean success = controller.addBuildingToSelectedStation(selectedBuilding);
        if (success) {
            BuildingTypeEnum replacedBuilding = selectedBuilding.getReplacesBuildings();
            boolean isReplacementPresent = replacedBuilding != null &&
                    controller.getCurrentSimulator().getStations().stream()
                            .filter(station -> station.equals(controller.getSelectedStation()))
                            .flatMap(station -> station.getExistingBuildings().stream())
                            .anyMatch(building -> building.getType() == replacedBuilding);

            if (isReplacementPresent) {
                System.out.println("Building " + selectedBuilding.getName() + " added, replacing " + replacedBuilding.getName() + ".");
            } else {
                System.out.println("Building " + selectedBuilding.getName() + " added successfully!");
                System.out.println("Current Budget: " + this.controller.getCurrentSimulator().getCurrentBudget() + ("$"));
            }
        } else {
            System.out.println("Could not add the building. No budget available for this operation.");
        }
    }
}


