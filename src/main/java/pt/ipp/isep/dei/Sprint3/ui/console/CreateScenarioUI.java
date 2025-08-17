package pt.ipp.isep.dei.Sprint3.ui.console;

import pt.ipp.isep.dei.Sprint3.controller.CreateScenarioController;
import pt.ipp.isep.dei.Sprint3.domain.*;
import pt.ipp.isep.dei.Sprint3.domain.constants.*;
import pt.ipp.isep.dei.Sprint3.ui.console.exceptions.CancelSelectedException;
import pt.ipp.isep.dei.Sprint3.ui.console.utils.Utils;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class CreateScenarioUI implements Runnable {

    private final CreateScenarioController controller;
    private Scenario scenario;
    private String name;
    private String description;
    private String mapName;
    private int startBudget;
    private int startYear;
    private CargoList affectedCargo;
    private CargoList portImports;
    private List<CargoType> portExports;
    private CargoList portSupply;
    private List<CargoType> portDemand;
    private List<FuelType> allowedFuelTypes;

    public CreateScenarioUI() {
        this.controller = new CreateScenarioController();
    }

    private void createScenario() {
        System.out.print(Utils.createHeader("CREATE SCENARIO MENU"));

        if(requestData()) {
            submitData();
        }
    }

    private boolean requestData() {
        try {
            mapName = requestMapName();
            this.scenario = this.controller.createScenarioInstance(mapName);
            System.out.println("Loading the selected map...");
            name = requestName();
            description = requestDescription();
            startBudget = requestStartBudget();
            startYear = requestStartYear();
            requestPortsBehavior();
            allowedFuelTypes = requestAllowedFuelTypes();
            affectedCargo = requestGenerationRedefinition();
            return true;
        } catch(RuntimeException e) {
            return false;
        }
    }

    private void submitData() {
        if(this.controller.addScenario(scenario, name, startYear, startBudget, description, portImports, portExports, portSupply, portDemand, allowedFuelTypes, affectedCargo)) {
            System.out.println("Scenario successfully created!");
        } else {
            System.out.println("Error: Scenario not created! Returning to Editor Menu.");
        }
    }

    private String requestMapName() {
        List<Map> repoMaps = this.controller.getMapList();
        List<String> mapNames = new ArrayList<>();

        for (Map map : repoMaps) {
            mapNames.add(map.getName());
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
                    mapNames.add(fileName);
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


    private String requestName() {
        boolean success = true;
        String scenarioName;
        do {
            scenarioName = Utils.readLineFromConsoleLoop("Enter the name of the scenario: ", success);
            success = Utils.checkForNoSpecialChars(scenarioName);
        } while(!success);
        return scenarioName;
    }

    private String requestDescription() {
        boolean success = true;
        String scenarioDescription;
        do {
            scenarioDescription = Utils.readLineFromConsoleLoop("Enter the description of the scenario: ", success);
            success = (scenarioDescription != null && !scenarioDescription.isBlank());
        } while(!success);
        return scenarioDescription;
    }

    private int requestStartBudget() {
        return Utils.readIntFromConsole("Enter the starting budget: ", 0, 2147483647);
    }

    private int requestStartYear() {
        return Utils.readIntFromConsole("Enter the start year (1829 - 2025): ", 1829, 2025);
    }

    private void requestPortsBehavior() {
        List<String> options = new ArrayList<>();
        options.add("import & export");
        options.add("transforming industry");
        options.add("import & export + transformingIndustry");
        List<Cargo> supply;
        List<Cargo> demand;
        int option = Utils.showAndSelectIndex(options, Utils.createHeader("PORTS DEFINITION MENU") + "Select the behavior of ports:");
        if(option == -1) {
            throw new CancelSelectedException();
        }
        try {
            this.portImports = requestImportsCargo((option != 1));
            this.portExports = requestExportsCargo((option != 1));
            requestTransformingFunctionality((option != 0));
        } catch(CancelSelectedException e) {
            requestPortsBehavior();
        }
    }

    private CargoType requestCargoType(List<CargoType> selectedCargoTypes, String header, boolean hasDone) {
        CargoType[] cargoTypes = this.controller.getCargoTypes();
        List<CargoType> availableCargoTypes = new ArrayList<>();
        for(CargoType cargoType : cargoTypes) {
            if(!selectedCargoTypes.contains(cargoType)) {
                availableCargoTypes.add(cargoType);
            }
        }
        List<String> options = new ArrayList<>();
        for(CargoType cargoType : availableCargoTypes) {
            options.add(cargoType.toString());
        }
        if(hasDone) {
            options.add("Done");
        }
        int option = Utils.showAndSelectIndex(options, header);
        if(option == -1) {
            throw new CancelSelectedException();
        }
        return (option == availableCargoTypes.size()) ? null : availableCargoTypes.get(option);
    }

    private CargoList requestImportsCargo(boolean hasImports) {
        CargoList resultList = new CargoList();
        if(!hasImports) {
            return resultList;
        }
        boolean doneSelected = false;
        List<CargoType> selectedCargoTypes = new ArrayList<>();
        do {
            CargoType selectedCargoType = requestCargoType(selectedCargoTypes, Utils.createHeader("IMPORTS MENU") + "Select a cargo to be imported:", (!selectedCargoTypes.isEmpty()));
            if(selectedCargoType != null) {
                int generationFactor = Utils.readIntFromConsole("Enter the generation factor (1-50): ", 1, 50);
                Cargo newCargo = this.controller.createCargo(this.scenario, selectedCargoType, generationFactor);
                resultList.add(newCargo);
                selectedCargoTypes.add(selectedCargoType);
            } else {
                doneSelected = true;
            }
        } while(!doneSelected);
        return resultList;
    }

    private List<CargoType> requestExportsCargo(boolean hasExports) {
        List<CargoType> resultList = new ArrayList<>();
        if(!hasExports) {
            return resultList;
        }
        boolean doneSelected = false;
        List<CargoType> selectedCargoTypes = new ArrayList<>();
        do {
            CargoType selectedCargoType = requestCargoType(selectedCargoTypes, Utils.createHeader("EXPORTS MENU") + "Select a cargo to be exported:", (!selectedCargoTypes.isEmpty()));
            if(selectedCargoType != null) {
                resultList.add(selectedCargoType);
                selectedCargoTypes.add(selectedCargoType);
            } else {
                doneSelected = true;
            }
        } while(!doneSelected);
        return resultList;
    }

    private void requestTransformingFunctionality(boolean hasTransformingFunctionality) {
        if(hasTransformingFunctionality) {
            List<IndustryEnum> transformingIndustryTypes = this.controller.getTransformingIndustryTypes();
            List<String> options = new ArrayList<>();
            for(IndustryEnum transformingIndustryType : transformingIndustryTypes) {
                options.add(transformingIndustryType.toString());
            }
            int option = Utils.showAndSelectIndex(options, Utils.createHeader("TRANSFORMING MENU") + "Select a transforming industry for the ports to act as:");
            if(option != -1) {
                IndustryEnum selectedIndustry = transformingIndustryTypes.get(option);
                this.portSupply = this.controller.getIndustrySupply(selectedIndustry);
                this.portDemand = this.controller.getIndustryDemand(selectedIndustry);
            } else {
                throw new CancelSelectedException();
            }
        } else {
            this.portSupply = new CargoList();
            this.portDemand = new ArrayList<>();
        }
    }

//    private void requestImportsCargo() {
//        CargoType[] cargoTypes = this.controller.getCargoTypes();
//        boolean doneSelected = false;
//        boolean success = false;
//        List<CargoType> selectedCargoTypes = new ArrayList<>();
//        do {
//            List<String> options = new ArrayList<>();
//            List<CargoType> availableCargoTypes = new ArrayList<>();
//            for(CargoType cargoType : cargoTypes) {
//                if(!selectedCargoTypes.contains(cargoType)) {
//                    availableCargoTypes.add(cargoType);
//                    options.add(cargoType.toString());
//                }
//            }
//            if(!portImports.isEmpty()) {
//                options.add("Done");
//            }
//            int option = Utils.showAndSelectIndex(options, "Select a cargo to be imported:");
//            if(option == -1) {
//                throw new CancelSelectedException();
//            } else if(option == availableCargoTypes.size()) {
//                doneSelected = true;
//            }
//            if(doneSelected) {
//                CargoType selectedCargoType = availableCargoTypes.get(option);
//                int generationFactor = Utils.readIntFromConsole("Enter the new generation factor (1-50): ", 1, 50);
//                if(this.controller.addToList<Cargo>(this.portImports, selectedCargoType, generationFactor)) {
//                    selectedCargoTypes.add(selectedCargoType);
//                    success = true;
//                } else {
//                    success = false;
//                }
//            }
//        } while(!doneSelected);
//    }

    private List<FuelType> requestAllowedFuelTypes() {
        FuelType[] fuelTypes = this.controller.getFuelTypes();
        List<FuelType> selectedFuelTypes = new ArrayList<>();
        boolean doneSelected = false;
        int option;
        do {
            List<FuelType> availableFuelTypes = new ArrayList<>();
            List<String> options = new ArrayList<>();
            for(FuelType fuelType : fuelTypes) {
                if(!selectedFuelTypes.contains(fuelType)) {
                    availableFuelTypes.add(fuelType);
                    options.add(fuelType.getName());
                }
            }
            if(!selectedFuelTypes.isEmpty()) {
                options.add("Done");
            }
            option = Utils.showAndSelectIndex(options, Utils.createHeader("FUEL TYPE LIST") + "Available Fuel Types:");
            if(option > -1 && option < availableFuelTypes.size()) {
                selectedFuelTypes.add(availableFuelTypes.get(option));
            } else if(option == availableFuelTypes.size()) {
                doneSelected = true;
            } else if(option == -1) {
                throw new CancelSelectedException();
            }
            showSelectedFuelTypes(selectedFuelTypes);
        } while(!doneSelected && selectedFuelTypes.size() < fuelTypes.length);
        return selectedFuelTypes;
    }

    private void showSelectedFuelTypes(List<FuelType> selectedFuelTypes) {
        System.out.print("Selected Fuel Types: ");
        for(int i = 0; i < selectedFuelTypes.size(); i++) {
            System.out.print(selectedFuelTypes.get(i).getName());
            if(i != selectedFuelTypes.size() - 1) {
                System.out.print(", ");
            }
        }
        System.out.println();
    }

    private CargoList requestGenerationRedefinition() {
        CargoType[] cargoTypes = this.controller.getCargoTypes();
        CargoList affectedCargoList = new CargoList();
        List<CargoType> selectedCargoTypes = new ArrayList<>();
        boolean doneSelected = false;
        do {
            CargoType selectedCargoType = this.requestCargoType(selectedCargoTypes, Utils.createHeader("CARGO LIST") + "Select a cargo type to alter its generating factor:", true);
            if(selectedCargoType != null) {
                int generationFactor = Utils.readIntFromConsole("Insert the new generating factor (amount of carriages produced) (1-50): ", 1, 50);
                selectedCargoTypes.add(selectedCargoType);
                Cargo newCargo = this.controller.createCargo(this.scenario, selectedCargoType, generationFactor);
                affectedCargoList.add(newCargo);
            } else {
                doneSelected = true;
            }
        } while(!doneSelected && affectedCargoList.size() < cargoTypes.length);
        return affectedCargoList;
    }

//    private List<HistoricalRestriction> requestHistoricalRestrictions() {
//        List<HistoricalRestriction> scenarioRestrictions = new ArrayList<>();
//        List<HistoricalRestrictionEnum> historicalRestrictions = new ArrayList<>(Arrays.asList(HistoricalRestrictionEnum.values()));
//        boolean doneSelected = false;
//        boolean validEventTimeRange;
//        List<String> options = new ArrayList<>();
//        for(HistoricalRestrictionEnum restriction : historicalRestrictions) {
//            options.add(restriction.getType());
//        }
//        options.add("Done");
//        int option;
//        do {
//            validEventTimeRange = false;
//            HistoricalRestrictionEnum selectedRestriction;
//            System.out.print(Utils.createHeader("HISTORICAL EVENT LIST"));
//            System.out.println("NOTE: Only one event can take place at any given time.");
//            option = Utils.showAndSelectIndex(options, String.format("Select a historical event (%d of 5):", scenarioRestrictions.size()));
//            if(option == historicalRestrictions.size()) {
//                doneSelected = true;
//            } else if(option == -1) {
//                throw new CancelSelectedException();
//            }
//            if(!doneSelected) {
//                selectedRestriction = historicalRestrictions.get(option);
//                validEventTimeRange = true;
//                int startYear = Utils.readIntFromConsole("Enter the start year of the event (1804 - 3000): ", 1804, 3000);
//                int endYear = Utils.readIntFromConsole("Enter the end year of the event (\"start year\" - 3000): ", startYear, 3000);
//                for(HistoricalRestriction restriction : scenarioRestrictions) {
//                    if(startYear >= restriction.getStartYear() && endYear <= restriction.getEndYear()) {
//                        validEventTimeRange = false;
//                    }
//                }
//                if(validEventTimeRange) {
//                    scenarioRestrictions.add(new HistoricalRestriction(startYear, endYear, selectedRestriction));
//                }
//            }
//        } while(!doneSelected && scenarioRestrictions.size() < MAX_HISTORICAL_RESTRICTIONS && !validEventTimeRange);
//        return (!scenarioRestrictions.isEmpty()) ? scenarioRestrictions : null;
//    }

    public void run() {

        this.createScenario();

        /*System.out.println("\n\n----------------- Scenario Management -----------------");
        System.out.println("1. Add Scenario");
        System.out.println("2. Increase industry productivity");
        System.out.println("3. Exit");
        System.out.print("Choose option: ");

        Scanner input = new Scanner(System.in);
        int option = input.nextInt();

        if (option == 1) {
            addScenario();
        } else if (option == 2) {
            increaseIndustryProductivity();
        }*/
    }
}