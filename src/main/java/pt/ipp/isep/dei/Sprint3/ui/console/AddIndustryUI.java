package pt.ipp.isep.dei.Sprint3.ui.console;

import pt.ipp.isep.dei.Sprint3.ui.gui.controller.SimulatorController;
import pt.ipp.isep.dei.Sprint3.domain.*;
import pt.ipp.isep.dei.Sprint3.controller.AddIndustryController;
import pt.ipp.isep.dei.Sprint3.domain.constants.CargoType;
import pt.ipp.isep.dei.Sprint3.domain.constants.IndustryTypeEnum;
import pt.ipp.isep.dei.Sprint3.domain.constants.IndustryEnum;
import pt.ipp.isep.dei.Sprint3.ui.console.menu.EditorUI;

import pt.ipp.isep.dei.Sprint3.ui.console.utils.Utils;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import static java.awt.SystemColor.menu;

public class AddIndustryUI implements Runnable {
    private AddIndustryController controller;
    private IndustryTypeEnum industryType;
    private String name;
    private CargoList supply;
    private List<CargoType> demand;
    private CargoList cargoList;
    private int x;
    private int y;
    private final List<Cargo> cargos = new ArrayList<>();
    private IndustryEnum selectedIndustry;
    private String mapName;


    // ------------------------------------
    // CONSTRUCTOR
    // ------------------------------------

    public AddIndustryController getController() {
        return controller;
    }

    public AddIndustryUI() {
        this.controller = new AddIndustryController();
    }


    @Override
    public void run() {
        System.out.println("\n\n----------------- Add Industry -----------------");

        if(requestData()) {
            submitIndustryData();
        }
    }

    // ------------------------------------
    // REQUEST DATA METHODS
    // ------------------------------------

    private boolean requestData() {
        try {
            mapName = requestMapName();

            // Type of industry
            industryType = requestIndustryType();

            //Coordinates of the industry
            x = requestX();
            y = requestY();

            IndustryEnum selectedIndustry = null;

            if (industryType == IndustryTypeEnum.MIXED) {
                System.out.println();
                System.out.println("Industry available: Port");

                // get a list of industries of the type chosen by the player
                name = "Port";
                supply = new CargoList();
                demand = new ArrayList<>();

            } else {

                List<IndustryEnum> industries = AddIndustryController.getIndustriesByType(industryType);

                if (industries.isEmpty()) {
                    System.out.println("No industries available for this type.");
                    run();
                    return false;
                }

                selectedIndustry = requestIndustryFromList(industries);

                // Show the data of the chosen industry
                System.out.println("--- Industry Details ---");
                System.out.println("Name: " + selectedIndustry.getName());
                System.out.printf("Coordinates: (%d, %d)\n", x, y);
                System.out.println("Supply: " + selectedIndustry.getSupplyAsString());

                if (industryType != IndustryTypeEnum.PRIMARY) {
                    System.out.println("Demand: " + selectedIndustry.getDemandAsString());
                }

                // Save industry data
                name = selectedIndustry.getName();
                supply = selectedIndustry.getSupply();
                demand = selectedIndustry.getDemand();

                boolean confirm = requestConfirmation("\n\nConfirm industry creation?");
                if (!confirm) {
                    System.out.println("industry creation cancelled!");
                    run();
                }
                return true;
            }
        }catch (RuntimeException e) {
            return false;
        }
        return false;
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

    private IndustryTypeEnum requestIndustryType() {
        List<IndustryTypeEnum> industryTypes = getController().getAllIndustryTypes();
        System.out.println();
        System.out.println("Select an industry type:");
        for (int i = 0; i < industryTypes.size(); i++) {
            System.out.printf("%d - %s%n", i + 1, industryTypes.get(i));
        }

        Scanner scanner = new Scanner(System.in);
        int option;
        do {
            System.out.print("Type your option: ");
            option = scanner.nextInt();
        } while (option < 1 || option > industryTypes.size());

        return industryTypes.get(option - 1);
    }

    private int requestX() {
        Scanner input = new Scanner(System.in);
        int x = 0;
        boolean valid = false;

        while (!valid) {
            System.out.println();
            System.out.print("Enter the X coordinate of the Industry: ");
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
            System.out.print("Enter the Y coordinate of the Industry: ");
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

    private int requestPositiveInt(String prompt) {
        Scanner scanner = new Scanner(System.in);
        int value;
        do {
            System.out.print(prompt);
            while (!scanner.hasNextInt()) {
                System.out.print("Invalid input. Try again: ");
                scanner.next();
            }
            value = scanner.nextInt();
        } while (value < 0);
        return value;
    }

    private IndustryEnum requestIndustryFromList(List<IndustryEnum> options) {
        Scanner scanner = new Scanner(System.in);
        System.out.println();
        System.out.println("Choose an industry from the list:");
        for (int i = 0; i < options.size(); i++) {
            System.out.println((i + 1) + ". " + options.get(i).getName());
        }

        int choice;
        do {
            System.out.print("Your choice: ");
            while (!scanner.hasNextInt()) {
                System.out.print("Invalid input. Try again: ");
                scanner.next();
            }
            choice = scanner.nextInt();
        } while (choice < 1 || choice > options.size());

        return options.get(choice - 1);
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

    // ------------------------------------
    // SUBMIT DATA METHOD
    // ------------------------------------

    private void submitIndustryData() {
        try {
            getController().addIndustry(
                    mapName,
                    name,
                    supply,
                    demand,
                    industryType,
                    cargoList,
                    x, y
            );

            System.out.println("Industry created successfully:" + name);
            EditorUI menu = new EditorUI();
            menu.run();

        } catch (IllegalStateException | IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
            EditorUI menu = new EditorUI();
            menu.run();
        }
    }
}
