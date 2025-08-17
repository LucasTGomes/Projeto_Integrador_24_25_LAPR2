package pt.ipp.isep.dei.Sprint3.controller;

import pt.ipp.isep.dei.Sprint3.repository.MapRepository;
import pt.ipp.isep.dei.Sprint3.repository.Repositories;


/**
 * Controller class responsible for handling the creation of maps.
 * Provides functionality to validate and create maps while interacting with a {@link MapRepository} for persistence.
 * It ensures proper validation of map inputs including checking the validity of map names and ensuring map dimensions are appropriate.
 */
public class CreateMapController {
    /**
     * The repository instance used for map data persistence operations
     */
    private MapRepository mapRepository;

    /**
     * Initializes a new instance of {@code CreateMapController} with the default {@link MapRepository} retrieved from {@link Repositories}.
     */
    public CreateMapController() {
        this.mapRepository = getMapRepository();
    }

    /**
     * Initializes a new instance of {@code CreateMapController} with the provided {@link MapRepository}.
     *
     * @param mapRepository the {@link MapRepository} to be used by this controller
     */
    public CreateMapController(MapRepository mapRepository) {
        this.mapRepository = mapRepository;
    }

    /**
     * Lazily initializes and retrieves the {@link MapRepository}.
     *
     * @return The instance of {@link MapRepository} used by this controller.
     */
    private MapRepository getMapRepository() {
        if (mapRepository == null) {
            Repositories repositories = Repositories.getInstance();
            mapRepository = repositories.getMapRepository();
        }
        return mapRepository;
    }

    /**
     * Creates a new map with the specified parameters by delegating it to the {@link MapRepository}.
     *
     * @param name  the name of the map to be created
     * @param sizeX the width of the map
     * @param sizeY the height of the map
     * @param scale the scale of the map
     * @throws IllegalArgumentException if the map name is empty or dimensions are non-positive.
     */
    public void createMap(String name, int sizeX, int sizeY, int scale) {
        mapRepository.createMap(name, sizeX, sizeY, scale);
    }
}
