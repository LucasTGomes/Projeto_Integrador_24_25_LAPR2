package pt.ipp.isep.dei.Sprint3.ui.console;

import pt.ipp.isep.dei.Sprint3.domain.constants.CargoType;
import pt.ipp.isep.dei.Sprint3.ui.gui.controller.SimulatorController;
import pt.ipp.isep.dei.Sprint3.controller.StationDetailsController;
import pt.ipp.isep.dei.Sprint3.domain.*;
import pt.ipp.isep.dei.Sprint3.domain.constants.StationCenterEnum;
import pt.ipp.isep.dei.Sprint3.ui.console.utils.Utils;
import java.util.List;
import java.util.stream.Collectors;

public class StationDetailsUI implements Runnable {

    private final StationDetailsController controller;

    public StationDetailsUI(SimulatorController simulatorController) {
        this.controller = new StationDetailsController(simulatorController);
    }

    public void run() {

        try {
            // Get current simulator
            Simulator simulator = controller.getCurrentSimulator();

            // 1. Ask controller for full station list
            Station station = selectStation();
            if (station == null) {
                System.out.println("No station selected. Returning to main menu.");
                return;
            }

            // 4. Get station details
            String stationName = station.getName();
            String stationType = station.getType().toString();
            int stationX = station.getX();
            int stationY = station.getY();
            StationCenterEnum center = station.getCenter();
            List<Building> buildingList = station.getExistingBuildings();
            CargoList supplyList = station.getSupplyCargo();
            List<CargoType> demandList = station.getDemand();

            // 5. Output station details
            System.out.println("\n--- Station Details ---");
            System.out.println("Name: " + stationName);
            System.out.println("Type: " + stationType);
            System.out.printf("Coordinates: (%d, %d)\n", stationX, stationY);

            if (stationType == "DEPOT" || stationType == "TERMINAL"){
                System.out.printf("Center: (%d, %d)\n", stationX, stationY);
            }else {
                System.out.println("Center: " + center);

            }

            System.out.println("\n--- Existing Buildings ---");
            if (buildingList.isEmpty()) {
                System.out.println("No buildings found in this station.");
            } else {
                for (Building building : buildingList) {
                    System.out.println("- " + building.getType());
                }
            }

            System.out.println("\n--- Cargo ---");
            if (supplyList.isEmpty()) {
                System.out.println("No cargo currently available in this station.");
            } else {
                System.out.println("Supply:");
                for (Cargo cargo : supplyList.toList()) {
                    System.out.printf("- %s: %d units\n", cargo.getCargoType(), cargo.getQuantity());
                }
                System.out.println("Demand:");
                for (CargoType cargoType : demandList) {
                    System.out.printf("- %s\n", cargoType);
                }
            }
        } catch (IllegalStateException | IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private Station selectStation() {
        List<Station> stationList = controller.getStationList();

        if (stationList.isEmpty()) {
            System.out.println("No stations available.");
            return null;
        }

        List<String> stationNames = stationList.stream()
                .map(Station::getName)
                .collect(Collectors.toList());

        int option = Utils.showAndSelectIndex(stationNames, "Select a station:");

        if (option == -1) {
            System.out.println("\nAction cancelled by user.");
            return null;
        }
        return stationList.get(option);
    }
}
