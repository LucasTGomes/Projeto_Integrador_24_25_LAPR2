package pt.ipp.isep.dei.Sprint3.controller;

import pt.ipp.isep.dei.Sprint3.domain.*;
import pt.ipp.isep.dei.Sprint3.domain.constants.*;
import pt.ipp.isep.dei.Sprint3.repository.MapRepository;
import pt.ipp.isep.dei.Sprint3.repository.Repositories;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Controller responsible for managing scenarios and interacting with map-related repositories.
 * This class provides functionality to create scenarios, retrieve maps, ports,
 * and other related elements.
 */
public class CreateScenarioController {

    private MapRepository mapRepository;

    /**
     * Default constructor.
     * Initializes the controller by acquiring a {@link MapRepository} instance from {@link Repositories}.
     */
    public CreateScenarioController() {
        getRepositories();
    }

    /**
     * Constructor for injecting a {@link MapRepository} dependency.
     * Primarily used for testing.
     *
     * @param mapRepository An instance of {@link MapRepository}.
     */
    public CreateScenarioController(MapRepository mapRepository) {
        this.mapRepository = mapRepository;
    }

    /**
     * Lazily initializes the {@link MapRepository} by acquiring it from {@link Repositories},
     * if it is not already initialized.
     */
    private void getRepositories() {
        if (mapRepository == null) {
            Repositories repositories = Repositories.getInstance();
            mapRepository = repositories.getMapRepository();
        }
    }

    /**
     * Retrieves the list of maps available in the repository.
     *
     * @return A {@link List} of {@link Map} objects stored in the repository.
     */
    public List<Map> getMapList() {
        return mapRepository.getMapList();
    }

    /**
     * Retrieves a map by its name.
     *
     * @param mapName The name of the map to retrieve.
     * @return An {@link Optional} containing the {@link Map} if it exists, or an empty {@link Optional} otherwise.
     */
    public Optional<Map> getMapByName(String mapName) {
        return mapRepository.getMapByName(mapName);
    }

    /**
     * Creates a new scenario and associates it with the selected map.
     *
     * @param mapName             The name of the map to which the scenario will be linked.
     * @return True if the operation was successful, otherwise returns False.
     * @throws IllegalArgumentException If the selected map is not found.
     */
    public Scenario createScenarioInstance(String mapName) {
        // Get the map object where the scenario will be stored
        Map map = getMapByName(mapName).orElseThrow(() ->
                new IllegalArgumentException("Selected map not found: " + mapName));
        return map.createScenarioInstance();
    }

    public CargoType[] getCargoTypes() {
        return CargoType.values();
    }

    public Cargo createCargo(Scenario scenario, CargoType cargoType, int frequency) {
        return scenario.createCargo(cargoType, frequency);
    }

    public List<IndustryEnum> getTransformingIndustryTypes() {
        return IndustryEnum.getTransformingIndustries();
    }

    public CargoList getIndustrySupply(IndustryEnum transformingIndustry) {
        return transformingIndustry.getSupply();
    }

    public List<CargoType> getIndustryDemand(IndustryEnum transformingIndustry) {
        return transformingIndustry.getDemand();
    }

    public FuelType[] getFuelTypes() {
        return FuelType.values();
    }

    /**
     * Retrieves a list of all industries present on a map with the given name.
     *
     * @param mapName The name or ID of the map.
     * @return A {@link List} of {@link Industry} objects present in the specified map.
     * @throws IllegalArgumentException If the map with the given name or ID is not found.
     */
    public List<Industry> getAllIndustries(String mapName) {
        Map map = getMapByName(mapName).orElseThrow(() ->
                new IllegalArgumentException("Selected map not found: " + mapName));

        return map.getIndustries();
    }

    public boolean addScenario(Scenario scenario, String name, int startYear, int startBudget, String description, CargoList imports, List<CargoType> exports, CargoList supply, List<CargoType> demand, List<FuelType> allowedFuelTypes, CargoList affectedCargo) {
        Map map = this.getMapByName(scenario.getMapName()).get();
        return map.addScenario(scenario, name, startYear, startBudget, description, imports, exports, supply, demand, allowedFuelTypes, affectedCargo);
    }
}