package pt.ipp.isep.dei.Sprint3.ui.console;

import pt.ipp.isep.dei.Sprint3.controller.AssignTrainRouteController;
import pt.ipp.isep.dei.Sprint3.domain.*;
import pt.ipp.isep.dei.Sprint3.domain.constants.CargoModeEnum;
import pt.ipp.isep.dei.Sprint3.ui.console.utils.Utils;
import pt.ipp.isep.dei.Sprint3.ui.gui.controller.SimulatorController;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class AssignTrainRouteUI implements Runnable {

    private final AssignTrainRouteController controller;
    private Train train;
    // private Route route;
    private List<Station> selectedStations;
    private List<List<Cargo>> cargosPerStation;

    public AssignTrainRouteUI(SimulatorController simulatorController) {
        this.controller = new AssignTrainRouteController(simulatorController);
        this.selectedStations = new ArrayList<>();
        this.cargosPerStation = new ArrayList<>();
    }

    @Override
    public void run() {
        this.train = selectTrain();
        if (train == null) {
            System.out.println("No train selected. Exiting.");
            return;
        }

        if (!requestRouteAssignment()) {
            System.out.println("Route assignment canceled.");
            return;
        }

        List<Station> allStations = controller.getStations();
        boolean addingStations = true;

        while (addingStations) {
            Station selectedStation = selectSingleStation(allStations, selectedStations);
            if (selectedStation == null) {
                System.out.println("No station selected. Exiting.");
                return;
            }

            // Check if path exists between last selected station and this one
            if (!selectedStations.isEmpty()) {
                Station lastStation = selectedStations.get(selectedStations.size() - 1);
                boolean pathExists = controller.checkIfPathExists(lastStation, selectedStation, false); // false or true depending on type of path
                if (!pathExists) {
                    System.out.println("No path exists between " + lastStation.getName() + " and " + selectedStation.getName() + ". Please select another station.");
                    continue;
                }
            }

            System.out.println("\nStation selected: " + selectedStation.getName());

            List<Cargo> cargos = selectedStation.getSupplyCargo().toList();
            if (cargos == null || cargos.isEmpty()) {
                System.out.println("No cargo available at this station.");
            } else {
                for (int i = 0; i < cargos.size(); i++) {
                    System.out.println((i + 1) + " - " + cargos.get(i));
                }
            }

            List<Cargo> selectedCargos = selectCargoFromStation(cargos);


            selectedStations.add(selectedStation);
            cargosPerStation.add(selectedCargos);

            List<String> options = List.of("Yes", "No");
            int option = Utils.showAndSelectIndex(options, "\nDo you want to add another station?");
            addingStations = (option == 0);
        }

        showRouteSummary(selectedStations, cargosPerStation);

        if (requestConfirmation()) {
            boolean success = controller.assignTrainWithStationsAndCargos(train, selectedStations, cargosPerStation);
            System.out.println(success
                    ? "Route assignment executed successfully!"
                    : "Failed to assign route. Try again.");
        } else {
            System.out.println("Route assignment canceled.");
        }
    }

    private Train selectTrain() {
        List<Train> trainList = controller.getCurrentSimulator().getTrainList().toList();
        if (trainList.isEmpty()) {
            System.out.println("No trains available.");
            return null;
        }

        List<String> trainDescriptions = new ArrayList<>();
        for (Train train : trainList) {
            trainDescriptions.add("Name: " + train.getName());
        }

        int option = Utils.showAndSelectIndex(trainDescriptions, "Select a train from the list:");
        return option == -1 ? null : trainList.get(option);
    }

    private boolean requestRouteAssignment() {
        List<String> options = List.of("Yes");
        int option = Utils.showAndSelectIndex(options, "\nAssign a route to this train?");
        return option == 0;
    }

    private Station selectSingleStation(List<Station> stationList, List<Station> alreadyChosen) {
        List<Station> available = new ArrayList<>();
        for (Station s : stationList) {
            if (!alreadyChosen.contains(s)) {
                available.add(s);
            }
        }

        if (available.isEmpty()) {
            System.out.println("No more stations available.");
            return null;
        }

        List<String> descriptions = new ArrayList<>();
        for (Station s : available) {
            descriptions.add(s.getName() + " (" + s.getType() + ")");
        }

        int option = Utils.showAndSelectIndex(descriptions, "\nSelect a station:");
        return (option == -1) ? null : available.get(option);
    }

    private List<Cargo> selectCargoFromStation(List<Cargo> cargos) {
        if (cargos == null || cargos.isEmpty()) return List.of();

        List<Cargo> selected = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.print("Select cargo numbers (e.g. 1 2 3) or 0 to skip: ");
            String input = scanner.nextLine().trim();
            if (input.isEmpty()) continue;

            String[] tokens = input.split("\\s+");
            boolean valid = true;
            selected.clear();

            for (String token : tokens) {
                try {
                    int num = Integer.parseInt(token);
                    if (num == 0) return List.of();
                    if (num < 1 || num > cargos.size()) throw new IllegalArgumentException();
                    Cargo cargo = cargos.get(num - 1);
                    if (!selected.contains(cargo)) {
                        selected.add(cargo);
                    } else {
                        System.out.println("Duplicate: " + num);
                        valid = false;
                        break;
                    }
                } catch (Exception e) {
                    System.out.println("Invalid input: " + token);
                    valid = false;
                    break;
                }
            }

            if (valid) break;
        }

        System.out.println("Selected cargo:");
        selected.forEach(c -> System.out.println("  - " + c));
        return selected;
    }

    /*
    private CargoModeEnum requestCargoMode() {
        CargoModeEnum[] cargoModes = CargoModeEnum.values();

        System.out.println();
        System.out.println("Select a cargo mode:");
        for (int i = 0; i < cargoModes.length; i++) {
            System.out.printf("%d - %s%n", i + 1, cargoModes[i]);
        }

        Scanner scanner = new Scanner(System.in);
        int option;
        do {
            System.out.print("Type your option: ");
            while (!scanner.hasNextInt()) {
                System.out.print("Invalid input. Please enter a number: ");
                scanner.next();
            }
            option = scanner.nextInt();
        } while (option < 1 || option > cargoModes.length);

        return cargoModes[option - 1];
    }
    */

    private void showRouteSummary(List<Station> stations, List<List<Cargo>> cargosPerStation) {
        System.out.println("\n\n--- ROUTE SUMMARY ---");
        for (int i = 0; i < stations.size(); i++) {
            Station station = stations.get(i);
            List<Cargo> cargos = cargosPerStation.get(i);

            System.out.println("\nStation: " + station.getName());
            if (cargos == null || cargos.isEmpty()) {
                System.out.println(" No cargo selected.");
            } else {
                System.out.println("  Cargo:");
                cargos.forEach(c -> System.out.println("   - " + c));
            }
        }
        System.out.println("\nRoute Path:");
        StringBuilder path = new StringBuilder();
        for (int i = 0; i < stations.size(); i++) {
            path.append(stations.get(i).getName());
            if (i != stations.size() - 1) {
                path.append(" -> ");
            }
        }
        System.out.println(path);


    }

    private boolean requestConfirmation() {
        List<String> options = List.of("Yes", "No");
        int option = Utils.showAndSelectIndex(options, "\nDo you confirm assigning this route?");
        return option == 0;
    }
}
