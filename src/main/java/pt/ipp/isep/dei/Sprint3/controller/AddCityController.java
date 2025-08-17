package pt.ipp.isep.dei.Sprint3.controller;

import pt.ipp.isep.dei.Sprint3.domain.City;
import pt.ipp.isep.dei.Sprint3.domain.Map;
import pt.ipp.isep.dei.Sprint3.repository.MapRepository;
import pt.ipp.isep.dei.Sprint3.repository.Repositories;


import java.util.List;
import java.util.Optional;


public class AddCityController {
    private MapRepository mapRepository;


    public AddCityController() {
        getMapRepository();
    }


    public AddCityController(MapRepository mapRepository) {
        this.mapRepository = mapRepository;
    }


    private MapRepository getMapRepository() {
        if (mapRepository == null) {
            mapRepository = Repositories.getInstance().getMapRepository();
        }
        return mapRepository;
    }


    public List<Map> getMapList() {
        return mapRepository.getMapList();
    }


    // Adiciona cidade com blocos manuais
    public void addCityWithManualHouseBlocks(String mapName, String cityName, int x, int y, int numHouseBlocks) {
        validateCityData(cityName, x, y);
        houseBlocksNumber(numHouseBlocks);

        Optional<Map> mapOptional = getMapRepository().getMapByName(mapName);
        if (mapOptional.isPresent()) {
            Map map = mapOptional.get();
            // Delegate validation, creation, and addition to the Map class
            map.createCity(cityName, x, y, numHouseBlocks);
        } else {
            throw new IllegalArgumentException("Map with name '" + mapName + "' not found.");
        }
    }


    // Adiciona cidade com blocos automáticos
    public void addCityWithAutomaticHouseBlocks(String mapName, String cityName, int x, int y) {
        validateCityData(cityName, x, y);


        Optional<Map> mapOptional = getMapRepository().getMapByName(mapName);
        if (mapOptional.isPresent()) {
            Map map = mapOptional.get();
            // Delegate validation, creation, and addition to the Map class
            map.createCity(cityName, x, y);
        } else {
            throw new IllegalArgumentException("Map with name '" + mapName + "' not found.");
        }
    }


    public boolean removeCity(String mapName, City city) {
        return mapRepository.getMapByName(mapName)
                .map(map -> {
                    map.removeCity(city);
                    return map.saveMap();
                })
                .orElse(false);
    }


    private void validateCityData(String name, int x, int y) {
        if (!name.matches("^[A-Za-z\\s]+$")) {
            throw new IllegalArgumentException("City name cannot contain special characters or digits");
        }
        if (x < 0) throw new IllegalArgumentException("X coordinate must be positive");
        if (y < 0) throw new IllegalArgumentException("Y coordinate must be positive");
    }


    private void houseBlocksNumber(int num) {
        if (num <= 0) throw new IllegalArgumentException("House blocks must be greater than zero");
    }


    public boolean cityNameExists(String mapName, String cityName) {
        return mapRepository.getMapByName(mapName)
                .map(map -> map.getCities().stream()
                        .anyMatch(c -> c.getName().equalsIgnoreCase(cityName)))
                .orElse(false);
    }


    public List<City> getCitiesList(String mapName) {
        return mapRepository.getMapByName(mapName)
                .map(Map::getCities)
                .orElse(List.of());
    }
}

