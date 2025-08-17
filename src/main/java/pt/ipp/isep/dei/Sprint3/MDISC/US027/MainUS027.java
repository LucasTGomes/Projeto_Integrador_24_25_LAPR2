package pt.ipp.isep.dei.Sprint3.MDISC.US027;

import pt.ipp.isep.dei.Sprint3.MDISC.CSVReader;
import pt.ipp.isep.dei.Sprint3.MDISC.GraphVisualizer;
import pt.ipp.isep.dei.Sprint3.MDISC.IllegalFileDataException;
import pt.ipp.isep.dei.Sprint3.MDISC.MainClasses.Simulator;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import static pt.ipp.isep.dei.Sprint3.MDISC.US027.DijkstraAlgorithm.calculatePathDistance;
import static pt.ipp.isep.dei.Sprint3.MDISC.US027.DijkstraAlgorithm.computeShortestPathThroughStops;

public class MainUS027 implements Runnable {
    public void run() {
        System.out.println("=====================================================");
        System.out.println("            Find Shortest Route - US027              ");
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
            System.out.println("Railway Lines CSV file loaded successfully!");

            System.out.print("Enter the CSV file path for stop stations:\n>> ");
            String stopStationCSVPath = input.nextLine().trim();
            if (stopStationCSVPath.isEmpty()) {
                System.out.println("Error: CSV file path cannot be empty.");
                return;
            }

            boolean stopStationsSuccess;
            try {
                stopStationsSuccess = reader.readStopStations(simulator, stopStationCSVPath);
            } catch (IllegalFileDataException e) {
                System.out.println("Error in stop stations CSV file: " + e.getMessage());
                return;
            }

            if (!stopStationsSuccess) {
                System.out.println("Error loading stop stations data: Invalid or incomplete stations data data.");
                return;
            }
            System.out.println("Stop Station CSV file loaded successfully!");

            int[] stopIndices = reader.getStopIndices();

            System.out.println("=====================================================");
            System.out.println("       Visualizing the railway network...            ");
            System.out.println("=====================================================");
            GraphVisualizer.visualize(simulator);
            System.out.println("Graph visualization completed!");

            System.out.println("\nChoose an option:");
            System.out.println("1. Use ALL railway lines.");
            System.out.println("2. Use ELECTRIFIED railway lines.");
            System.out.print(">> ");
            int choice = input.nextInt();
            double[][] graph;

            switch (choice) {
                case 1:
                    System.out.println("You selected: ALL railway lines.");
                    graph = simulator.getWeightedAdjacencyMatrix(false);
                    break;
                case 2:
                    System.out.println("You selected: Only ELECTRIFIED railway lines.");
                    graph = simulator.getWeightedAdjacencyMatrix(true);
                    break;
                default:
                    System.out.println("Invalid option. Exiting the program.");
                    return;
            }

            System.out.println("=====================================================");
            System.out.println("     Computing shortest route through stops...       ");
            System.out.println("=====================================================");

            int[] fullPathArray = computeShortestPathThroughStops(graph, simulator, stopIndices);
            if (fullPathArray == null) {
                return;
            }

            List<Integer> fullPath = new ArrayList<>();
            for (int i = 0; i < fullPathArray.length; i++) {
                fullPath.add(fullPathArray[i]);
            }

            System.out.println("\nShortest path through all stop stations:");
            for (int i = 0; i < fullPath.size(); i++) {
                String stationName = simulator.getStations().get(fullPath.get(i)).getName();
                if (i == fullPath.size() - 1) {
                    System.out.println(stationName);
                } else {
                    System.out.print(stationName + " -> ");
                }
            }

            double totalDistance = calculatePathDistance(graph, fullPathArray);
            System.out.println("Total distance of the Path: " + totalDistance + "km");

            GraphVisualizer.visualize(simulator, fullPath);
        } finally {
            input.close();
            System.out.println("\nProgram Completed Successfully");
        }
    }
}