package pt.ipp.isep.dei.Sprint3.controller;

import pt.ipp.isep.dei.Sprint3.domain.Map;
import pt.ipp.isep.dei.Sprint3.domain.Scenario;
import pt.ipp.isep.dei.Sprint3.domain.Simulator;
import pt.ipp.isep.dei.Sprint3.repository.MapRepository;
import pt.ipp.isep.dei.Sprint3.repository.Repositories;

import java.util.List;
import java.util.Optional;

/**
 * Controller for creating simulators in the railway network.
 */
public class CreateSimulatorController {
    private MapRepository mapRepository;

    /**
     * Constructs a CreateSimulatorController with default repository.
     */
    public CreateSimulatorController() {
        this.mapRepository = getMapRepository();
    }

    /**
     * Constructs a CreateSimulatorController with the specified repository.
     *
     * @param mapRepository the map repository
     */
    public CreateSimulatorController(MapRepository mapRepository) {
        this.mapRepository = mapRepository;
    }

    /**
     * Retrieves the map repository.
     *
     * @return the map repository
     */
    private MapRepository getMapRepository() {
        if (mapRepository == null) {
            Repositories repositories = Repositories.getInstance();
            mapRepository = repositories.getMapRepository();
        }
        return mapRepository;
    }

    /**
     * Gets a map by its name.
     *
     * @param mapName the name of the map
     * @return the map
     * @throws IllegalArgumentException if the map is not found
     */
    public Map getMapByName(String mapName) {
        return mapRepository.getMapByName(mapName)
                .orElseThrow(() -> new IllegalArgumentException("Map not found: " + mapName));
    }

    /**
     * Gets a scenario by its name from a list of scenarios.
     *
     * @param scenarioList the list of scenarios
     * @param scenarioName the name of the scenario
     * @return an Optional containing the scenario, or empty if not found
     */
    public Optional<Scenario> getScenarioByName(List<Scenario> scenarioList, String scenarioName) {
        return scenarioList.stream()
                .filter(scenario -> scenario != null && scenario.getName().equalsIgnoreCase(scenarioName))
                .findFirst();
    }

    /**
     * Initiates creation of a simulator for the specified scenario.
     *
     * @param mapName        the name of the map
     * @param scenarioName   the name of the scenario
     * @param startingBudget the starting budget for the simulator
     * @return the created simulator
     * @throws IllegalArgumentException if map or scenario is not found
     */
    public Simulator createSimulator(String mapName, String scenarioName, double startingBudget) {
        Map map = getMapByName(mapName);
        List<Scenario> scenarioList = map.getScenarios();
        Scenario scenario = getScenarioByName(scenarioList, scenarioName)
                .orElseThrow(() -> new IllegalArgumentException("Scenario not found: " + scenarioName));
        return scenario.createSimulator(map, scenario);
    }
}

//public class CreateSimulatorController {
//    private MapRepository mapRepository;
//
//    public CreateSimulatorController() {
//        getMapRepository();
//    }
//
//    public CreateSimulatorController(MapRepository mapRepository) {
//        this.mapRepository = mapRepository;
//    }
//
//    private MapRepository getMapRepository() {
//        if (mapRepository == null) {
//            Repositories repositories = Repositories.getInstance();
//            mapRepository = repositories.getMapRepository();
//        }
//        return mapRepository;
//    }
//
//    public Map getMapByName(String mapName) {
//        return mapRepository.getMapByName(mapName).orElseThrow(() ->
//                new IllegalArgumentException("Selected map not found: " + mapName));
//    }
//
//    public Optional<Scenario> getScenarioByName(List<Scenario> scenarioList, String scenarioName) {
//        return scenarioList.stream()
//                .filter(scenario -> scenario != null && scenario.getType().equalsIgnoreCase(scenarioName))
//                .findFirst();
//    }
//
//    public void addSimulator(String mapName, String scenarioName, double startingBudget) {
//        Map map = getMapByName(mapName);
//        List<Scenario> scenarioList = map.getScenarios();
//        Scenario scenario = getScenarioByName(scenarioList, scenarioName).get();
//    }
//}
