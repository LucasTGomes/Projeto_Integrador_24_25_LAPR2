package pt.ipp.isep.dei.Sprint3.ui.console.menu;

import pt.ipp.isep.dei.Sprint3.ui.console.StationDetailsUI;
import pt.ipp.isep.dei.Sprint3.ui.gui.controller.SimulatorController;
import pt.ipp.isep.dei.Sprint3.domain.Map;
import pt.ipp.isep.dei.Sprint3.domain.Scenario;
import pt.ipp.isep.dei.Sprint3.domain.Simulator;
import pt.ipp.isep.dei.Sprint3.repository.Repositories;
import pt.ipp.isep.dei.Sprint3.ui.console.*;
import pt.ipp.isep.dei.Sprint3.ui.console.utils.Utils;

import java.util.ArrayList;
import java.util.List;

/**
 * User interface for player interactions in the railway simulator.
 */
public class PlayerUI implements Runnable {
    private SimulatorController simulatorController;
    private Scenario scenario;
    private Simulator simulator;

    /**
     * Constructs a PlayerUI.
     */
    public PlayerUI() {
        this.simulatorController = new SimulatorController();
    }

    @Override
    public void run() {
        System.out.println("\n\n--- PLAYER MENU ------------------------\n");

        try {
            if (this.simulator == null) {
                if (!selectMapScenarioAndSimulator()) {
                    MainMenuUI mainMenuUI = new MainMenuUI();
                    mainMenuUI.run();
                    return;
                }
            }
            // Show player menu
            List<MenuItem> options = new ArrayList<>();
            options.add(new MenuItem("Build a Station (US05)", new BuildStationUI(simulatorController)));
            options.add(new MenuItem("Upgrade a Station (US06)", new UpgradeStationUI(simulatorController)));
            options.add(new MenuItem("List all Stations (US07)", new StationDetailsUI(simulatorController)));
            // options.add(new MenuItem("Build a Railway Line (US08"), new BuildRailwayLineUI());
            options.add(new MenuItem("Buy Locomotive (US09)", new BuyLocomotiveUI(simulatorController)));
            options.add(new MenuItem("Assign Train to Route (US10)", new AssignTrainRouteUI(simulatorController)));
            // options.add(new MenuItem("List all Trains (US11)"), new ListTrainUI());
            // options.add(new MenuItem("Run Simulator (US12"), new RunSimulatorUI());
            int option = Utils.showAndSelectIndex(options, "Select an option:");
            if ((option >= 0) && (option < options.size())) {
                options.get(option).run();
                run();
            } else {
                MainMenuUI mainMenuUI = new MainMenuUI();
                mainMenuUI.run();
            }
        } catch (IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
            MainMenuUI mainMenuUI = new MainMenuUI();
            mainMenuUI.run();
        }
    }

    /**
     * Lets user select a map and scenario first, then choose to start a new simulator or load an existing one.
     * @return true if successful, false if user cancels
     * @throws IllegalStateException if selected map, scenario, or simulator is invalid
     */
    private boolean selectMapScenarioAndSimulator() {
        // Select map
        List<Map> maps = Repositories.getInstance().getMapRepository().getMapList();
        if (maps.isEmpty()) {
            System.out.println("Error: No maps available. Please create a map in the Editor Menu.");
            return false;
        }
        List<String> mapOptions = new ArrayList<>();
        for (Map map : maps) {
            mapOptions.add(map.getName());
        }
        int mapIndex = Utils.showAndSelectIndex(mapOptions, "Select a map:");
        if (mapIndex == -1) {
            return false;
        }
        String selectedMapName = mapOptions.get(mapIndex);

        // Select scenario
        Map selectedMap = Repositories.getInstance().getMapRepository().getMapByName(selectedMapName)
                .orElseThrow(() -> new IllegalStateException("Map not found: " + selectedMapName));
        List<Scenario> scenarios = selectedMap.getScenarios();
        if (scenarios.isEmpty()) {
            System.out.println("Error: No scenarios available for this map. Please create a scenario in the Editor Menu.");
            return false;
        }
        List<String> scenarioOptions = new ArrayList<>();
        for (Scenario scenario : scenarios) {
            scenarioOptions.add(scenario.getName());
        }
        int scenarioIndex = Utils.showAndSelectIndex(scenarioOptions, "Select a scenario:");
        if (scenarioIndex == -1) {
            return false;
        }
        String selectedScenarioName = scenarioOptions.get(scenarioIndex);

        // Set scenario
        for (Scenario s : scenarios) {
            if (s.getName().equals(selectedScenarioName)) {
                this.scenario = s;
                break;
            }
        }

        // Choose to start new simulator or load existing
        List<String> options = new ArrayList<>();
        options.add("Start a New Simulator");
        options.add("Load an Existing Simulator");
        int choice = Utils.showAndSelectIndex(options, "Select an option:");
        if (choice == -1) {
            return false;
        }
        if (choice == 0) {
            return createNewSimulator(selectedMap, selectedMapName, selectedScenarioName);
        } else {
            return loadExistingSimulator(selectedMapName, selectedScenarioName);
        }
    }

    /**
     * Creates a new simulator for the selected map and scenario.
     * @param selectedMap the selected map
     * @param selectedMapName the name of the selected map
     * @param selectedScenarioName the name of the selected scenario
     * @return true if successful, false if creation fails
     * @throws IllegalStateException if simulator creation fails
     */
    private boolean createNewSimulator(Map selectedMap, String selectedMapName, String selectedScenarioName) {
        this.simulator = scenario.createSimulator(selectedMap, this.scenario);
        if (this.simulator == null) {
            throw new IllegalStateException("Simulator not initialized for scenario: " + selectedScenarioName);
        }
        int simulatorCount = this.scenario.getSimulators().size();
        String simulatorId = selectedScenarioName + "_Simulation" + simulatorCount;
        this.simulator.setMapName(selectedMapName);
        this.simulator.setScenarioName(selectedScenarioName);
        this.simulator.setSimulatorId(simulatorId);

        this.simulatorController.startSimulator(this.simulator);
        this.simulatorController.keepSelectedScenario(scenario);

        return true;
    }

    /**
     * Loads an existing simulator from the scenario's simulator list.
     * @param selectedMapName the name of the selected map
     * @param selectedScenarioName the name of the selected scenario
     * @return true if successful, false if no simulators available
     * @throws IllegalStateException if selected simulator is invalid
     */
    private boolean loadExistingSimulator(String selectedMapName, String selectedScenarioName) {
        List<Simulator> simulators = this.scenario.getSimulators();
        if (simulators.isEmpty()) {
            System.out.println("Error: No simulators available for this scenario. Please create a new simulator.");
            return false;
        }
        List<String> simulatorOptions = new ArrayList<>();
        for (Simulator sim : simulators) {
            simulatorOptions.add("ID: " + sim.getSimulatorId() + ", Map: " + sim.getMapName() + ", Scenario: " + sim.getScenarioName());
        }
        int simulatorIndex = Utils.showAndSelectIndex(simulatorOptions, "Select a simulator:");
        if (simulatorIndex == -1) {
            return false;
        }
        this.simulator = simulators.get(simulatorIndex);
        simulatorController.startSimulator(this.simulator);
        this.simulatorController.keepSelectedScenario(scenario);
        System.out.println("Loaded Simulator - ID: " + this.simulator.getSimulatorId() + ", Map: " + selectedMapName + ", Scenario: " + selectedScenarioName);
        return true;
    }
}