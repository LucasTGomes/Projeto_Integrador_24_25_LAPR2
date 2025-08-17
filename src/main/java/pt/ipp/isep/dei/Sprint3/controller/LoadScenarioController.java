package pt.ipp.isep.dei.Sprint3.controller;

import pt.ipp.isep.dei.Sprint3.domain.Map;
import pt.ipp.isep.dei.Sprint3.repository.MapRepository;
import pt.ipp.isep.dei.Sprint3.repository.Repositories;

import java.util.List;
import java.util.Optional;

public class LoadScenarioController {
    private MapRepository mapRepository;

    /**
     * Default constructor.
     * Initializes the controller by acquiring a {@link MapRepository} instance from {@link Repositories}.
     */
    public LoadScenarioController() {
        getRepositories();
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
}
