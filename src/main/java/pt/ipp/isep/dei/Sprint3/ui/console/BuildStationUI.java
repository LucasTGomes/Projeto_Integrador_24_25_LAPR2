package pt.ipp.isep.dei.Sprint3.ui.console;

import pt.ipp.isep.dei.Sprint3.ui.gui.controller.SimulatorController;
import pt.ipp.isep.dei.Sprint3.controller.BuildStationController;

import pt.ipp.isep.dei.Sprint3.domain.Simulator;
import pt.ipp.isep.dei.Sprint3.domain.constants.*;
import pt.ipp.isep.dei.Sprint3.ui.console.menu.PlayerUI;
import pt.ipp.isep.dei.Sprint3.ui.console.utils.Utils;

import java.util.ArrayList;
import java.util.List;

/**
 * User interface for building stations in the railway simulator.
 */
public class BuildStationUI implements Runnable {
    private final BuildStationController controller;
    private int x;
    private int y;
    private StationTypeEnum stationType;
    private StationCenterEnum center;
    private String stationName;


    /**
     * Constructs a BuildStationUI, retrieving the current scenario
     */
    public BuildStationUI(SimulatorController simulatorController) {
        this.controller = new BuildStationController(simulatorController);
    }

    @Override
    public void run() {
        System.out.println("\n\n--- BUILD STATION -----------------");

        try {
            Simulator simulator = this.controller.getCurrentSimulator();
            // Request coordinates
            requestCoordinates();

            // Check location availability
            if (!controller.checksIfLocationIsAvailable(x, y)) {
                System.out.println("Error: Location is not available! Please try another location.");
                return;
            }
            System.out.println("Location is available!");

            // Request station type
            requestStationType();

            // Check budget
            if (!controller.hasSufficientBudget()) {
                System.out.println("Error: Insufficient budget to build " + stationType.getName() +
                        ". Required: $" + stationType.getCost());
                return;
            }



            // Request center if Station type
            if (stationType == StationTypeEnum.STATION) {
                requestStationCenter();
            }

            // Get station name
            stationName = controller.getStationName(x, y);

            // Show data and request confirmation
            if (!confirmData()) {
                System.out.println("Station creation cancelled.");
                return;
            }

            // Build station
            controller.buildStation(stationName, x, y, stationType, center);
            System.out.println("Current Budget: " + simulator.getCurrentBudget() + "€");
            System.out.println("Station created successfully: " + stationName);
        } catch (IllegalStateException | IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void requestCoordinates() {
        x = Utils.readIntFromConsole("Enter coordinate X: ", 0, controller.getCurrentSimulator().getGrid().getSizeX() - 1);
        y = Utils.readIntFromConsole("Enter coordinate Y: ", 0, controller.getCurrentSimulator().getGrid().getSizeY() - 1);
    }

    private void requestStationType() {
        List<String> types = new ArrayList<>();
        for (StationTypeEnum type : StationTypeEnum.values()) {
            types.add(type.getName());
        }
        int index = Utils.showAndSelectIndex(types, "Choose station type (Depot, Station, Terminal):");
        if (index == -1) {
            PlayerUI playerUI = new PlayerUI();
            playerUI.run();
        }
        stationType = controller.getStationType(types.get(index));
        controller.keepStationType(stationType);
    }

    private void requestStationCenter() {
        List<String> centers = new ArrayList<>();
        for (StationCenterEnum c : StationCenterEnum.values()) {
            centers.add(c.name());
        }
        int index = Utils.showAndSelectIndex(centers, "Choose station center (NE, SE, NW, SW):");
        center = StationCenterEnum.valueOf(centers.get(index));
        System.out.println("Center selected successfully: " + center);
    }

    private boolean confirmData() {
        String centerStr = center != null ? ", Center: " + center : "";
        System.out.println("\n\n--- STATION DATA -----------------");
        System.out.printf("Name: %s\nType: %s\nCoordinates: (%d,%d)%s\nCost: $%d\n",
                stationName, stationType.getName(), x, y, centerStr, stationType.getCost());

        List<String> options = new ArrayList<>();
        options.add("Yes");
        int option = Utils.showAndSelectIndex(options, "Confirm station creation?");
        return option == 0;
    }
}