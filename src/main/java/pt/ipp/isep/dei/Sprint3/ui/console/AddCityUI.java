package pt.ipp.isep.dei.Sprint3.ui.console;


import pt.ipp.isep.dei.Sprint3.controller.AddCityController;
import pt.ipp.isep.dei.Sprint3.controller.CreateMapController;
import pt.ipp.isep.dei.Sprint3.domain.City;
import pt.ipp.isep.dei.Sprint3.domain.Map;
import pt.ipp.isep.dei.Sprint3.domain.constants.HouseBlockOptionEnum;
import pt.ipp.isep.dei.Sprint3.ui.console.menu.EditorUI;
import pt.ipp.isep.dei.Sprint3.ui.console.menu.MenuItem;
import pt.ipp.isep.dei.Sprint3.ui.console.utils.Utils;


import java.io.File;
import java.util.*;


/**
 * User interface for adding and removing cities in a map management system.
 * <p>
 * This class provides functionality for interacting with the user via the console,
 * allowing them to add new cities, remove existing cities, and manage maps. The UI
 * is run as a console-based application.
 * </p>
 */
public class AddCityUI implements Runnable {
    private final AddCityController controller;
    private String mapName;
    private String cityName;
    private int X;
    private int Y;
    private int numHouseBlock;
    private HouseBlockOptionEnum houseBlockOption;


    /**
     * Default constructor for the {@code AddCityUI}.
     * <p>
     * This initializes a new {@link AddCityController} and ensures a default map
     * named "Test" with dimensions 10x10 is created via the {@link CreateMapController}.
     * </p>
     */
    public AddCityUI() {
        controller = new AddCityController();
    }


    /**
     * Retrieves the {@link AddCityController} instance associated with this UI.
     *
     * @return The {@link AddCityController} instance.
     */
    private AddCityController getController() {
        return controller;
    }


    /**
     * Runs the main user interface for city management.
     * <p>
     * Displays a basic menu where the user can choose to add a city,
     * remove a city, or exit the application by entering the corresponding option.
     * </p>
     * <ul>
     *     <li>Option 1: Add a city</li>
     *     <li>Option 2: Remove a city</li>
     *     <li>Option 3: Back to Editor Menu</li>
     * </ul>
     */
    @Override
    public void run() {
        addCity();
    }

    private void addCity() {
        System.out.println("\n\n----------------- Add City -----------------");

        if(requestData()) {
            submitData();
        }
    }


    private boolean requestData() {
        try {
            mapName = requestMapName();
            cityName = requestCityName();
            X = requestX();
            Y = requestY();
            houseBlockOption = selectBlockOption();


            // if it gets here, the option will never be invalid
            if (houseBlockOption == HouseBlockOptionEnum.MANUAL) {
                numHouseBlock = requestNumHouseBlock();


                if (numHouseBlock <= 0) {
                    System.out.println("Invalid number of house blocks! Please try again");
                    numHouseBlock = requestNumHouseBlock();
                }
            } else {
                System.out.println("Automatic block option selected");
            }
            return true;
        } catch (RuntimeException e) {
            return false;
        }
    }


    private String requestMapName() {
        List<Map> repoMaps = this.controller.getMapList();
        List<String> mapNames = new ArrayList<>();

        for (Map map : repoMaps) {
            if (map.getScenarios() == null || map.getScenarios().isEmpty()) {
                mapNames.add(map.getName());
            }
        }

        File mapsDir = new File("maps");
        if (!mapsDir.exists()) {
            mapsDir.mkdir();
        }

        File[] mapFiles = mapsDir.listFiles((dir, name) -> name.endsWith(".ser"));
        if (mapFiles != null) {
            for (File file : mapFiles) {
                String fileName = file.getName().replace(".ser", "");

                boolean existsInRepo = false;
                for (Map map : repoMaps) {
                    if (map.getName().equals(fileName)) {
                        existsInRepo = true;
                        break;
                    }
                }
                if (!existsInRepo && !mapNames.contains(fileName)) {
                    Map loadedMap = Map.loadMap(fileName);
                    if (loadedMap != null && (loadedMap.getScenarios() == null || loadedMap.getScenarios().isEmpty())) {
                        mapNames.add(fileName);
                    }
                }
            }
        }

        if (mapNames.isEmpty()) {
            System.out.println("\nError: No maps available! Please create or load a map first.");
            throw new IllegalStateException();
        }

        int option = Utils.showAndSelectIndex(mapNames, "Select the map:");
        return mapNames.get(option);
    }


    private String requestCityName() {
        Scanner input = new Scanner(System.in);
        String cityName = "";
        boolean valid = false;


        while (!valid) {
            System.out.print("Enter the name of the city: ");
            cityName = input.nextLine().trim();
            if (cityName.isEmpty()) {
                System.out.println("City name cannot be empty! Please try again.");
            } else if (getController().cityNameExists(mapName, cityName)) {
                System.out.println("City name already exists in this map! Are you sure you want to continue? (Y/N).");
                String confirm = input.nextLine().trim();
                if (!confirm.equalsIgnoreCase("Y")) {
                    return requestCityName();
                }
                valid = true;
            } else {
                valid = true;
            }
        }


        return cityName;
    }


    private int requestX() {
        Scanner input = new Scanner(System.in);
        int x = 0;
        boolean valid = false;


        while (!valid) {
            System.out.print("Enter the X coordinate of the city: ");
            if (input.hasNextInt()) {
                x = input.nextInt();
                valid = true;
            } else {
                System.out.println("Invalid input. Please enter a valid integer.");
                input.next();
            }
        }


        return x;
    }


    private int requestY() {
        Scanner input = new Scanner(System.in);
        int y = 0;
        boolean valid = false;


        while (!valid) {
            System.out.print("Enter the Y coordinate of the city: ");
            if (input.hasNextInt()) {
                y = input.nextInt();
                valid = true;
            } else {
                System.out.println("Invalid input. Please enter a valid integer.");
                input.next();
            }
        }


        return y;
    }


    /**
     * Ask the user if they want MANUAL or AUTOMATIC blocks, and repeat until a valid
     * integer is obtained. Use Utils.readIntFromConsole to protect against invalid input.
     */
    private HouseBlockOptionEnum selectBlockOption() {
        HouseBlockOptionEnum[] options = HouseBlockOptionEnum.values();


        System.out.println("Select the block option:");
        for (int i = 0; i < options.length; i++) {
            System.out.printf("%d - %s%n", i + 1, options[i].getDisplayOption());
        }


        int choice = Utils.readIntFromConsole(
                String.format("Choose option (1-%d): ", options.length),
                1,
                options.length
        );


        HouseBlockOptionEnum selected = options[choice - 1];
        System.out.println("Selected Option: " + selected.getDisplayOption());
        return selected;
    }




    private int requestNumHouseBlock() {
        Scanner input = new Scanner(System.in);
        int numHouseBlock = 0;


        while (true) {
            System.out.print("Enter the number of house blocks (1-30): ");
            if (input.hasNextInt()) {
                numHouseBlock = input.nextInt();
                if (numHouseBlock > 0 && numHouseBlock <= 30) {
                    return numHouseBlock;
                } else {
                    throw new IllegalStateException("Invalid number of house blocks! Must be between 1 and 30.");
                }
            } else {
                System.out.println("Invalid input. Please enter a valid integer.");
                input.next();
            }
        }
    }

    private void submitData() {
        Optional<City> city = Optional.empty();

        try {
            if (houseBlockOption == HouseBlockOptionEnum.MANUAL) {
                getController().addCityWithManualHouseBlocks(mapName, cityName, X, Y, numHouseBlock);
            } else {
                getController().addCityWithAutomaticHouseBlocks(mapName, cityName, X, Y);
            }
            System.out.println("City successfully added!");
            System.out.println("Do you wish to continue? (Y|N).");


            Scanner input = new Scanner(System.in);
            String confirm = input.nextLine().trim();


            if (confirm.equalsIgnoreCase("Y")) {
                addCity();
            } else {
                run();
            }
        } catch (IllegalStateException | IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
            EditorUI menu = new EditorUI();
            menu.run();
            ;
        }


    }
}

