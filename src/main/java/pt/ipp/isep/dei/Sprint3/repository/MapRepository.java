package pt.ipp.isep.dei.Sprint3.repository;

import pt.ipp.isep.dei.Sprint3.domain.Map;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Repository class for managing and storing map objects.
 * This class is designed to handle all functionality related to maps, such as creating, retrieving, and adding entities to maps.
 */
public class MapRepository implements Serializable {
    private static final long serialVersionUID = 1L;
    /**
     * The list containing all maps managed by this repository.
     * Initialized as an empty ArrayList upon repository creation.
     */
    private final List<Map> mapList;

    /**
     * Constructs a new instance of the MapRepository with an empty list of maps.
     */
    public MapRepository() {mapList = new ArrayList<>();}

    /**
     * Creates a new map and adds it to the repository.
     * Before creating the map, this method checks if a map with the specified name already exists.
     *
     * @param name The name of the map to be created. Must be unique.
     * @param sizeX The horizontal size of the map.
     * @param sizeY The vertical size of the map.
     * @return The newly created {@link Map}.
     * @throws IllegalArgumentException if a map with the given name already exists.
     */
    public Map createMap(String name, int sizeX, int sizeY, int scale) {
        if (getMapByName(name).isPresent()) {
            throw new IllegalArgumentException("Map name already exists: " + name);
        }
        // Check if a file with the same name exists
        File mapFile = new File("maps/" + name + ".ser");
        if (mapFile.exists()) {
            throw new IllegalArgumentException("A map file with the name '" + name + "' already exists in the maps directory.");
        }

        Map map = new Map(name, sizeX, sizeY,scale);

        if(!addMap(map)) {
            throw new IllegalArgumentException("A map could not be added to the maps directory.");
        }

        new File("maps").mkdirs();
        boolean saved = map.saveMap();
        if (!saved) {
            mapList.remove(map);
            throw new IllegalStateException("Failed to save map: " + name);
        }

        return map;
    }

    /**
     * Retrieves the list of all maps stored in the repository.
     *
     * @return A list containing all {@link Map} objects in the repository.
     */
    public List<Map> getMapList() {
        return mapList;
    }

    /**
     * Adds a new map to the repository.
     *
     * @param map the {@link Map} object to be added to the repository
     * @throws IllegalArgumentException if the provided map is null
     */
    public boolean addMap(Map map) {
        if(validateMap(map)){
            mapList.add(map);
            return true;
        }
        return false;
    }

    /**
     * Validates whether the specified map is unique compared to existing maps in the map list.
     *
     * @param newMap the map to be validated for uniqueness
     * @return {@code true} if the map is unique (not present in the map list),
     *         {@code false} if the map already exists in the map list
     */
    private boolean validateMap(Map newMap) {
        for (Map map : mapList) {
            if (map.equals(newMap)) {
                return false;
            }
        }
        return true;
    }

    /**
     * Retrieves a map from the repository by its name.
     *
     * @param name The name of the map to retrieve.
     * @return An {@link Optional} containing the map if found, or an empty {@link Optional} if no such map exists.
     */
    public Optional<Map> getMapByName(String name) {
        try {
            Optional<Map> optional = mapList.stream()
                    .filter(map -> map != null && map.getName().equals(name))
                    .findFirst();

            if (optional.isPresent()) {
                return optional;
            }

            Map loadedMap = Map.loadMap(name);
            if (loadedMap != null) {
                return Optional.of(loadedMap);
            }

            return Optional.empty();

        } catch (NullPointerException e) {
            return Optional.empty();
        }
    }
}
