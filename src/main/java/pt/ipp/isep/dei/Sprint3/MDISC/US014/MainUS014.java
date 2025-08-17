package pt.ipp.isep.dei.Sprint3.MDISC.US014;

import pt.ipp.isep.dei.Sprint3.MDISC.GraphVisualizer;
import pt.ipp.isep.dei.Sprint3.MDISC.IllegalFileDataException;
import pt.ipp.isep.dei.Sprint3.MDISC.MainClasses.Simulator;
import pt.ipp.isep.dei.Sprint3.MDISC.MainClasses.Station;
import pt.ipp.isep.dei.Sprint3.MDISC.US013.Matrix;
import pt.ipp.isep.dei.Sprint3.MDISC.CSVReader;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

import static pt.ipp.isep.dei.Sprint3.MDISC.US014.RoutePlanner.*;

public class MainUS014 implements Runnable {
    public void run() {
        System.out.println("=====================================================");
        System.out.println("       Find Maintenance Route - US014         ");
        System.out.println("=====================================================");

        Scanner input = new Scanner(System.in);
        CSVReader reader = new CSVReader();
        Simulator simulator = new Simulator();

        try {
            System.out.print("Enter the CSV file path for stations:\n>> ");
            String stationsCSVPath = input.nextLine().trim();
            if (stationsCSVPath.isEmpty()) {
                System.out.println("Error: CSV file path cannot be empty.");
                return;
            }

            boolean stationsSuccess;
            try {
                stationsSuccess = reader.readStationsCSV(simulator, stationsCSVPath);
            } catch (IllegalFileDataException e) {
                System.out.println("Error in station CSV file: " + e.getMessage());
                return;
            }

            if (!stationsSuccess) {
                System.out.println("Error loading stations: Invalid or incomplete station data.");
                return;
            }
            System.out.println("Stations loaded successfully!");

            System.out.print("Enter the CSV file path for railway lines:\n>> ");
            String linesCSVPath = input.nextLine().trim();
            if (linesCSVPath.isEmpty()) {
                System.out.println("Error: CSV file path cannot be empty.");
                return;
            }

            boolean linesSuccess;
            try {
                linesSuccess = reader.readLinesCSV(simulator, linesCSVPath);
            } catch (IllegalFileDataException e) {
                System.out.println("Error in railway lines CSV file: " + e.getMessage());
                return;
            }

            if (!linesSuccess) {
                System.out.println("Error loading railway lines: Invalid or incomplete railway line data.");
                return;
            }
            System.out.println("Railway lines CSV file loaded successfully!");

            System.out.println("=====================================================");
            System.out.println("       Visualizing the railway network...            ");
            System.out.println("=====================================================");
            GraphVisualizer.visualize(simulator);
            System.out.println("Graph visualization completed!");

            System.out.println("Building adjacency matrices from railway data...");
            Matrix allRailwayLinesMatrix;
            Matrix electrifiedAdjacencyMatrix;
            try {
                allRailwayLinesMatrix = simulator.getAdjancencyMatrix(false);
                electrifiedAdjacencyMatrix = simulator.getEletricAdjancencyMatrix();
            } catch (IllegalStateException e) {
                System.out.println("Error: Simulator state is invalid for building adjacency matrices: " + e.getMessage());
                return;
            } catch (Exception e) {
                System.out.println("Unexpected error while building adjacency matrices: " + e.getMessage());
                e.printStackTrace();
                return;
            }

            System.out.println("\nChoose an option:");
            System.out.println("1. Use ALL railway lines.");
            System.out.println("2. Use ELECTRIFIED railway lines.");
            System.out.print(">> ");
            int choice = input.nextInt();
            Matrix choiceMatrix;
            int[][] selectedMatrix;

            switch (choice) {
                case 1:
                    System.out.println("You selected: ALL railway lines.");
                    selectedMatrix = allRailwayLinesMatrix.getMatrix();
                    choiceMatrix = allRailwayLinesMatrix.calculateTransitiveClosure();
                    break;
                case 2:
                    System.out.println("You selected: Only ELECTRIFIED railway lines.");
                    selectedMatrix = electrifiedAdjacencyMatrix.getMatrix();
                    choiceMatrix = electrifiedAdjacencyMatrix.calculateTransitiveClosure();
                    break;
                default:
                    System.out.println("Invalid option. Exiting the program.");
                    return;
            }

            boolean isConnected = isConnected(choiceMatrix);

            if (!isConnected) {
                System.out.println("The graph is not connected. There is no Eulerian path.");
            } else {
                System.out.println("The graph is connected. Checking for an Eulerian path...");
                int oddDegree = getOddDegree(selectedMatrix);
                if (oddDegree == 0) {
                    System.out.println("The graph has a FULL Eulerian path. You can start from any station:");

                    List<String> possibleStations = new ArrayList<>();
                    if (choice == 1) {
                        List<Station> stations = simulator.getStations();
                        for (Station station : stations) {
                            possibleStations.add(station.getName());
                        }
                    } else {
                        possibleStations = getPossibleStartStationsUsingElectricLines(simulator, selectedMatrix);
                    }

                    System.out.println("Possible starting stations based on railway lines:");
                    for (int i = 0; i < possibleStations.size(); i++) {
                        System.out.println(i + 1 + " - " + possibleStations.get(i));
                    }

                    try {
                        System.out.print("Enter the starting station id: ");
                        int startStationIndex = input.nextInt();
                        System.out.println("You selected: ID " + startStationIndex + " - Name: " + possibleStations.get(startStationIndex - 1));

                        // Call findEulerianPath and convert int[] to List<Integer>
                        int[] eulerPathArray = findEulerianPath(selectedMatrix, startStationIndex - 1);
                        List<Integer> eulerPath = new ArrayList<>();
                        for (int vertex : eulerPathArray) {
                            eulerPath.add(vertex);
                        }
                        List<Integer> reorganizedPath = reorganizeEulerPath(eulerPath, startStationIndex - 1);
                        if (eulerPath.isEmpty()) {
                            System.out.println("No Eulerian Path or Cycle could be found for the selected starting station.");
                        } else {
                            System.out.println("Eulerian Path or Cycle found:");
                            for (int i = 0; i < reorganizedPath.size(); i++) {
                                int stationIndex = reorganizedPath.get(i);
                                System.out.print(possibleStations.get(stationIndex));
                                if (i < reorganizedPath.size() - 1) {
                                    System.out.print(" -> ");
                                }
                            }
                            System.out.println();
                        }
                    } catch (InputMismatchException e) {
                        System.out.println("Invalid input!");
                        input.nextLine();
                    }

                } else if (oddDegree == 2) {
                    System.out.println("The graph has a SEMI Eulerian path. You can start from the following stations:");
                    System.out.println("PRINT STATIONS...");

                    List<String> possibleStartStations = findPossibleStartStationsSemiEulerian(simulator, selectedMatrix);

                    System.out.println("Possible starting stations based on electric lines:");
                    for (int i = 0; i < possibleStartStations.size(); i++) {
                        System.out.println(i + 1 + " - " + possibleStartStations.get(i));
                    }
                    try {
                        System.out.print("Enter the starting station id: ");
                        int startStationIndex = input.nextInt();

                        if (startStationIndex <= 0 || startStationIndex > possibleStartStations.size()) {
                            System.out.println("Invalid station ID! Please try again!");
                        } else {
                            System.out.println("You selected: ID " + startStationIndex + " - Name: " + possibleStartStations.get(startStationIndex - 1));

                            // Call findEulerianPath and convert int[] to List<Integer>
                            int[] eulerPathArray = findEulerianPath(selectedMatrix, startStationIndex - 1);
                            List<Integer> eulerPath = new ArrayList<>();
                            for (int vertex : eulerPathArray) {
                                eulerPath.add(vertex);
                            }
                            List<Station> stations = simulator.getStations();
                            if (eulerPath.isEmpty()) {
                                System.out.println("No Eulerian Path or Cycle could be found for the selected starting station.");
                            } else {
                                if (!eulerPath.get(0).equals(eulerPath.get(eulerPath.size() - 1))) {
                                    if (startStationIndex == 1) {
                                        System.out.println("Eulerian Path or Cycle found:");
                                        for (int i = 0; i < eulerPath.size(); i++) {
                                            int stationIndex = eulerPath.get(i);
                                            System.out.print(stations.get(simulator.getElectricLinesIndexes()[stationIndex]).getName());
                                            if (i < eulerPath.size() - 1) {
                                                System.out.print(" -> ");
                                            }
                                        }
                                        System.out.println();
                                    } else {
                                        List<Integer> reorganizedPath = reverseOpenEulerPath(eulerPath);
                                        System.out.println("Eulerian Path or Cycle found:");
                                        for (int i = 0; i < reorganizedPath.size(); i++) {
                                            int stationIndex = reorganizedPath.get(i);
                                            System.out.print(stations.get(simulator.getElectricLinesIndexes()[stationIndex]).getName());
                                            if (i < reorganizedPath.size() - 1) {
                                                System.out.print(" -> ");
                                            }
                                        }
                                        System.out.println();
                                    }
                                } else {
                                    System.out.println("Eulerian Path or Cycle found:");
                                    for (int i = 0; i < eulerPath.size(); i++) {
                                        int stationIndex = eulerPath.get(i);
                                        System.out.print(stations.get(simulator.getElectricLinesIndexes()[stationIndex]).getName());
                                        if (i < eulerPath.size() - 1) {
                                            System.out.print(" -> ");
                                        }
                                    }
                                    System.out.println();
                                }
                            }
                        }
                    } catch (InputMismatchException e) {
                        System.out.println("Invalid input!");
                        input.nextLine();
                    }
                } else {
                    System.out.println("The graph does not have an Eulerian or Semi-Eulerian path.");
                }
            }
        } finally {
            input.close();
            System.out.println("Program Completed Successfully");
        }
    }
}