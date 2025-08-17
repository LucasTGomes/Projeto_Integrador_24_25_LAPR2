package pt.ipp.isep.dei.Sprint3.ui.console;

import pt.ipp.isep.dei.Sprint3.controller.CreateMapController;
import pt.ipp.isep.dei.Sprint3.domain.Map;
import pt.ipp.isep.dei.Sprint3.domain.Scenario;
import pt.ipp.isep.dei.Sprint3.repository.MapRepository;
import pt.ipp.isep.dei.Sprint3.repository.Repositories;
import pt.ipp.isep.dei.Sprint3.ui.console.authorization.AuthenticationUI;
import pt.ipp.isep.dei.Sprint3.ui.console.menu.DevTeamUI;
import pt.ipp.isep.dei.Sprint3.ui.console.menu.EditorUI;
import pt.ipp.isep.dei.Sprint3.ui.console.menu.MenuItem;
import pt.ipp.isep.dei.Sprint3.ui.console.utils.Utils;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import java.util.Optional;

import java.util.regex.Pattern;

/**
 * User interface class for managing the creation and display of maps.
 * Provides an interactive console menu to users for creating maps, viewing the list of maps,
 * or navigating back to the main menu.
 */
public class CreateMapUI implements Runnable {
    /**
     * Controller responsible for managing map creation operations.
     */
    private final CreateMapController controller;

    /**
     * The name of the map
     * */
    private String name;

    /**
     * The horizontal size/dimension of the map (in cells)
     * Must be a positive integer
     */
    private int sizeX;

    /**
     * The vertical size/dimension of the map (in cells)
     * Must be a positive integer
     */
    private int sizeY;

    /**
     * The scale of the map representing how many kilometers each cell corresponds to
     * Must be a positive integer number
     */
    private int scale;

    /**
     * Default constructor for initializing the UI.
     * Instantiates the {@link CreateMapController} used to process map creation operations.
     */
    public CreateMapUI() {
        this.controller = new CreateMapController();
    }

    /**
     * Retrieves the associated {@link CreateMapController}.
     *
     * @return The controller instance.
     */
    private CreateMapController getController() {
        return this.controller;
    }

    /**
     * Runs the main menu for map operations.
     * Options include creating a map, seeing the map list, or navigating to the main menu.
     */
    @Override
    public void run() {
        System.out.println("\n\n--- CREATE MAP MENU -----------------");

        System.out.println("1. Create Map");
        System.out.println("0. Go to Main Menu");

        int option = Utils.readIntFromConsole("Choose option: ", 0, 1);

        if (option == 1) {
            createMap();
        }else{
            EditorUI menu = new EditorUI();
            menu.run();
        }
    }

    /**
     * Handles the map creation process by requesting user input
     * and submitting the data to create the new map.
     */
    private void createMap() {
        System.out.println("\n\n--- MAP CREATION -----------------");
        requestData();
        submitData();
    }

    /**
     * Collects the name and dimensions of the map from the user.
     * The method ensures that the gathered data is valid by validating the name and ensuring dimensions are positive.
     */
    private void requestData() {
        name = requestMapName();
        sizeX = requestPositiveInt("Enter the map width (columns): ");
        sizeY = requestPositiveInt("Enter the map height (rows): ");
        scale = requestScale();

        System.out.println("\n\n--- MAP DATA -----------------\n");
        System.out.printf("Map Name: %s\n Width (Columns): %d (Real Dimensions: %d km)\n Height (Rows): %d (Real Dimensions: %d km)\n Scale: 1 cell represents %d km", name, sizeX,(sizeX * scale), sizeY, (sizeY * scale), scale);
    }

    /**
     * Prompts the user to provide a valid map name.
     * The name must not be duplicated, empty, or contain invalid characters.
     *
     * @return The valid map name provided by the user.
     */
    private String requestMapName() {
        String mapName;
        do {
            mapName = Utils.readLineFromConsole("Enter map name: ");
            if (isValidMapName(mapName, Repositories.getInstance().getMapRepository())) {
                System.out.println("Invalid map name: The name must not be duplicated, empty, or contain invalid characters.");
            }
        } while (isValidMapName(mapName, Repositories.getInstance().getMapRepository()));
        return mapName;
    }

    /**
     * Checks if the provided name is valid for use as a map name (and as a file name).
     *
     * @param name the name to be checked
     * @param mapRepository the repository to check for name duplicates
     * @return {@code true} if the name is valid, {@code false} otherwise
     */
    public static boolean isValidMapName(String name, MapRepository mapRepository) {
        if (name == null || name.isBlank()) {
            return true;
        }

        if (mapRepository != null && mapRepository.getMapByName(name).isPresent()) {
            return true;
        }

        String invalidCharsRegex = "[\\\\/:*?'´ºª=()#$%&!+~^`\"<>|\\s]";
        Pattern pattern = Pattern.compile(invalidCharsRegex);
        if (pattern.matcher(name).find()) {
            return true;
        }

        String trimmedName = name.trim();
        if (trimmedName.isEmpty()) {
            return true;
        }

        if (trimmedName.startsWith(".") || trimmedName.contains("..")) {
            return true;
        }

        return false;
    }

    /**
     * Prompts the user to enter a positive integer with the specified prompt message.
     *
     * @param prompt The message displayed to prompt the user for input.
     * @return A valid positive integer provided by the user.
     */
    private int requestPositiveInt(String prompt) {
        return Utils.readIntFromConsole(prompt, 20, Integer.MAX_VALUE);
    }

    /**
     * Prompts the user to enter a positive integer from the console and displays the entered value.
     * The method ensures the entered value is within the valid range (0 to Integer.MAX_VALUE).
     *
     * @return the positive integer entered by the user
     */
    private int requestScale() {
        int number = Utils.readIntFromConsole("Enter the map scale : ", 1, Integer.MAX_VALUE);
        System.out.printf("1 cell represents %d km", number);
        return number;
    }

    /**
     * Displays a confirmation prompt to the user with "Yes" as the only option and returns the user's selection.
     *
     * @param prompt the confirmation message to display to the user
     * @return true if the user selects "Yes", false otherwise (though with only "Yes" option, this might always return true)
     */
    private boolean requestConfirmation(String prompt) {
        List<String> options = new ArrayList<>();
        options.add("Yes");
        int option = Utils.showAndSelectIndex(options, prompt);
        return (option == 0);
    }

    /**
     * Submits the collected map data to create a new map.
     * The user is required to confirm the creation. If successful, the map will be instantiated and saved by the repository.
     * Handles errors during map creation and allows the user to return to the main menu afterward.
     */
    private void submitData() {
        boolean confirm = requestConfirmation("\n\nConfirm map creation?");
        if (!confirm) {
            System.out.println("Map creation cancelled!");
            run();
            return;
        }
        boolean mapCreated = false;
        while (!mapCreated) {
            try {
                // Delegate map creation to the controller, which uses the repository
                getController().createMap(name, sizeX, sizeY, scale);
                mapCreated = true;

                // Verify the map in the repository
                Repositories repositories = Repositories.getInstance();
                MapRepository mapRepository = repositories.getMapRepository();
                Optional<Map> savedMap = mapRepository.getMapByName(name);
                if (savedMap.isPresent()) {
                    System.out.println("Map details: \n" + savedMap.get());
                } else {
                    System.out.println("Error: Map not found in repository after creation.");
                    run();
                    return;
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Error creating map: " + e.getMessage());
                System.out.println("Please enter a different map name.");
                requestData();
                confirm = requestConfirmation("\n\nConfirm map creation?");
                if (!confirm) {
                    System.out.println("Map creation cancelled.");
                    run();
                    return;
                }
            } catch (IllegalStateException e) {
                System.out.println("Error saving map to file: " + e.getMessage());
                System.out.println("Map creation failed. Please try again.");
                run();
                return;
            } catch (Exception e) {
                System.out.println("Unexpected error during map creation: " + e.getMessage());
                System.out.println("Please try again.");
                run();
                return;
            }
        }
        EditorUI menu = new EditorUI();
        menu.run();
    }
}
