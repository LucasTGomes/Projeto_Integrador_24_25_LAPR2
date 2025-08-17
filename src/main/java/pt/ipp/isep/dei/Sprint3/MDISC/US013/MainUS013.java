package pt.ipp.isep.dei.Sprint3.MDISC.US013;

import pt.ipp.isep.dei.Sprint3.MDISC.Enum.FuelType;
import pt.ipp.isep.dei.Sprint3.MDISC.Enum.StationTypeEnum;
import pt.ipp.isep.dei.Sprint3.MDISC.GraphVisualizer;
import pt.ipp.isep.dei.Sprint3.MDISC.MainClasses.Simulator;
import pt.ipp.isep.dei.Sprint3.MDISC.CSVReader;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MainUS013 implements Runnable {
    public void run (){
        Simulator simulator = new Simulator();
        CSVReader csvReader = new CSVReader();
        Scanner input = new Scanner(System.in);
        String stationNamesFilePath = "";
        boolean validInput = false;
        while(!validInput) {
            System.out.println("=====================================================");
            System.out.println("      Find Connectivity Between Station - US013      ");
            System.out.println("=====================================================");
            System.out.print("Enter the CSV file path for the station names:\n>> ");
            stationNamesFilePath = input.nextLine();
            if (new File(stationNamesFilePath).exists()) {
                validInput = true;
            } else {
                System.out.println("Error: File does not exist.\nTry again.");
            }
        }
        if(csvReader.readStationsCSV(simulator, stationNamesFilePath)) {
            System.out.println("File read successfully!");
        }
        String railwayLinesFilePath = "";
        validInput = false;
        while(!validInput) {
            System.out.print("Enter the CSV file path for the railway lines::\n>> ");
            railwayLinesFilePath = input.nextLine();
            if(new File(railwayLinesFilePath).exists()) {
                validInput = true;
            } else {
                System.out.println("Error: File does not exist.\nTry again.");
            }
        }
        if(csvReader.readLinesCSV(simulator, railwayLinesFilePath)) {
            System.out.println("File read successfully!");
        }
        FuelType fuelType = null;
        validInput = false;
        int fuelInput = 0;
        while(!validInput) {
            System.out.println("Choose fuel type:");
            System.out.println("1. Steam");
            System.out.println("2. Diesel");
            System.out.println("3. Electricity");
            System.out.print(">> ");
            String temp = input.nextLine();
            try {
                fuelInput = Integer.parseInt(temp);
            } catch (NumberFormatException e) {
                System.out.println("Error: Invalid input type.\nTry again.");
                continue;
            }
            switch(fuelInput) {
                case 1:
                    fuelType = FuelType.STEAM;
                    validInput = true;
                    break;
                case 2:
                    fuelType = FuelType.DIESEL;
                    validInput = true;
                    break;
                case 3:
                    fuelType = FuelType.ELECTRICITY;
                    validInput = true;
                    break;
                default:
                    System.out.println("Error: Invalid input.\nTry again.");
            }
        }
        List<StationTypeEnum> chosenStationTypes = new ArrayList<>();
        validInput = false;
        int stationInput = 0;
        while(!validInput) {
            System.out.println("Choose station types to be considered:");
            System.out.println("1. Only Depots");
            System.out.println("2. Only Stations");
            System.out.println("3. Only Terminals");
            System.out.println("4. Depots and Stations");
            System.out.println("5. Depots and Terminals");
            System.out.println("6. Stations and Terminals");
            System.out.println("7. All Station types");
            System.out.print(">> ");
            String temp = input.nextLine();
            try {
                stationInput = Integer.parseInt(temp);
            } catch (NumberFormatException e) {
                System.out.println("Error: Invalid input type.\nTry again.");
                continue;
            }
            if(stationInput >= 1 && stationInput <= 7) {
                validInput = true;
                if(stationInput == 1 || stationInput == 4 || stationInput == 5 || stationInput == 7) {
                    chosenStationTypes.add(StationTypeEnum.DEPOT);
                }
                if(stationInput == 2 || stationInput == 4 || stationInput == 6 || stationInput == 7) {
                    chosenStationTypes.add(StationTypeEnum.STATION);
                }
                if(stationInput == 3 || stationInput == 5 || stationInput == 6 || stationInput == 7) {
                    chosenStationTypes.add(StationTypeEnum.TERMINAL);
                }
            } else {
                System.out.println("Error: Invalid input.\n Try again.");
            }
        }
        boolean doPathsExist = simulator.verifyIfTrainCanTravelToStations(chosenStationTypes, (fuelType == FuelType.ELECTRICITY));
        String resultOuputText = "";
        if(!doPathsExist) {
            resultOuputText += "not";
        }
        String[] trainOutputTexts = {
                "A diesel",
                "A steam",
                "An electric"
        };
        String[] stationOutputTexts = {
                "from any depot to another depot",
                "from any station to another station",
                "from any terminal to another terminal",
                "from any depot or station to another depot or station",
                "from any depot or terminal to another depot or terminal",
                "from any station or terminal to another station or terminal",
                "from any station of any type to another station of any type"
        };
        System.out.printf("%s train can%s travel %s.\n", trainOutputTexts[fuelInput - 1], resultOuputText, stationOutputTexts[stationInput - 1]);

        System.out.println("Proceed to Graph Visualization...");
        System.out.println("=====================================================");
        System.out.println("       Visualizing the railway network...            ");
        System.out.println("=====================================================");
        GraphVisualizer.visualize(simulator);
        System.out.println("Graph visualization completed!");
    }
}
