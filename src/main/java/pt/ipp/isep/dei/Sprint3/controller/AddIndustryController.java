package pt.ipp.isep.dei.Sprint3.controller;

import pt.ipp.isep.dei.Sprint3.domain.*;
import pt.ipp.isep.dei.Sprint3.domain.constants.CargoType;
import pt.ipp.isep.dei.Sprint3.domain.constants.IndustryTypeEnum;
import pt.ipp.isep.dei.Sprint3.domain.constants.IndustryEnum;
import pt.ipp.isep.dei.Sprint3.repository.MapRepository;
import pt.ipp.isep.dei.Sprint3.repository.Repositories;
import pt.ipp.isep.dei.Sprint3.domain.Map;
import pt.ipp.isep.dei.Sprint3.ui.gui.controller.SimulatorController;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;


public class AddIndustryController {
    private MapRepository mapRepository;
    private SimulatorController simulatorController;

    // Default constructor to acquire repositories
    public AddIndustryController() {
        getMapRepository();
    }

    public AddIndustryController(SimulatorController simulatorController) {
        this.simulatorController = simulatorController;
    }

    public List<Map> getMapList() {
        return getMapRepository().getMapList();
    }

    // Constructor for testing with injected dependencies
    public AddIndustryController(MapRepository mapsRepository) {
        this.mapRepository = mapsRepository;
    }

    private MapRepository getMapRepository() {
        if (mapRepository == null) {
            Repositories repositories = Repositories.getInstance();
            mapRepository = repositories.getMapRepository();
        }
        return mapRepository;
    }

    public List<IndustryTypeEnum> getAllIndustryTypes() {
        return List.of(IndustryTypeEnum.values());
    }

    private void validateIndustryData( IndustryTypeEnum industryType, int x, int y) {
        if (industryType == null) {
            throw new IllegalArgumentException("Industry type cannot be null");
        }
        if (x < 0 || y < 0) {
            throw new IllegalArgumentException("Coordinates must be non-negative");
        }
    }

    public static List<IndustryEnum> getIndustriesByType(IndustryTypeEnum industryType) {
        List<IndustryEnum> industriesByType = new ArrayList<>();
        for (IndustryEnum industry : IndustryEnum.values()) {
            if (industry.getType() == industryType) {
                industriesByType.add(industry);
            }
        }
        return industriesByType;
    }

    public void addIndustry(String mapName, String name, CargoList supply, List<CargoType> demand,
                            IndustryTypeEnum industryType,
                            CargoList cargoList, int x, int y) {

        Optional<Map> mapOptional = getMapRepository().getMapByName(mapName);
        if (mapOptional.isPresent()) {
            Map map = mapOptional.get();
            // Delegate validation, creation, and addition to the Map class
            map.createIndustry(name, supply, demand, cargoList, industryType, x, y);
        } else {
            throw new IllegalArgumentException("Map with name '" + mapName + "' not found.");
        }
    }
}