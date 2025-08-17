package pt.ipp.isep.dei.Sprint3.MDISC;

import pt.ipp.isep.dei.Sprint3.MDISC.Enum.StationTypeEnum;
import pt.ipp.isep.dei.Sprint3.MDISC.MainClasses.RailwayLine;
import pt.ipp.isep.dei.Sprint3.MDISC.MainClasses.Simulator;
import pt.ipp.isep.dei.Sprint3.MDISC.MainClasses.Station;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

/**
 * The CSVReader class provides functionality to read railway network data from CSV files.
 * It supports reading both station data and railway line data, with validation of the input format.
 */
public class CSVReader {
    /**
     * Constructs a new CSVReader instance.
     */
    public CSVReader() {}

    /**
     * Validates a single line from the stations CSV file.
     *
     * @param line the CSV line to validate
     * @return true if the line is valid
     * @throws IllegalFileDataException if the line format is invalid or contains invalid data
     */
    private boolean validateStationsCSVLine(String line) {
        final char[] validStationTypes = StationTypeEnum.getInitials();
        if(line != null && !line.isBlank()) {
            String[] parts = line.split(";");
            boolean isValidStation = false;
            for(int i = 0; i < validStationTypes.length; i++) {
                if(parts[0].charAt(0) == validStationTypes[i]) {
                    isValidStation = true;
                }
            }
            if(isValidStation) {
                return true;
            } else {
                throw new IllegalFileDataException("Error: Invalid station type for starting station at line " + line);
            }
        } else {
            throw new IllegalFileDataException("Error: Line cannot be empty.");
        }
    }

    /**
     * Validates a single line from the railway lines CSV file.
     *
     * @param simulator the simulator instance containing existing stations
     * @param line the CSV line to validate
     * @return true if the line is valid
     * @throws IllegalFileDataException if the line format is invalid or contains invalid data
     */
    private boolean validateLinesCSVLine(Simulator simulator, String line) {
        final char[] validStationTypes = StationTypeEnum.getInitials();

        if (line != null && !line.isBlank()) {
            String[] parts = line.split(";");
            if (parts.length == 4) {
                // Validate starting station type
                boolean isValidStation = false;
                for (int i = 0; i < validStationTypes.length; i++) {
                    if (parts[0].charAt(0) == validStationTypes[i]) {
                        isValidStation = true;
                    }
                }
                if (!isValidStation) {
                    throw new IllegalFileDataException("Error: Invalid station type for starting station at line " + line);
                }

                String fromStationName = parts[0];
                isValidStation = simulator.getStations().stream()
                        .anyMatch(station -> station.getName().equals(fromStationName));
                if (!isValidStation) {
                    throw new IllegalFileDataException("Error: Starting station not found for line " + line);
                }

                isValidStation = false;
                for (int i = 0; i < validStationTypes.length; i++) {
                    if (parts[1].charAt(0) == validStationTypes[i]) {
                        isValidStation = true;
                    }
                }
                if (!isValidStation) {
                    throw new IllegalFileDataException("Error: Invalid station type for ending station at line " + line);
                }
                String toStationName = parts[1];
                isValidStation = simulator.getStations().stream()
                        .anyMatch(station -> station.getName().equals(toStationName));
                if (!isValidStation) {
                    throw new IllegalFileDataException("Error: Ending station not found for line " + line);
                }

                if (!(parts[2].equals("1") || parts[2].equals("0"))) {
                    throw new IllegalFileDataException("Error: Invalid value for \"electrified / not electrified\" (1/0) at line " + line);
                }
                try {
                    Integer.parseInt(parts[3]);
                } catch (NumberFormatException e) {
                    throw new IllegalFileDataException("Error: Invalid value type for line distance (must be Integer) at line " + line);
                }
                return true;
            } else {
                throw new IllegalFileDataException("Error: Invalid line format at line " + line);
            }
        } else {
            return false;
        }
    }

    /**
     * Reads station data from a CSV file and adds them to the simulator.
     *
     * @param simulator the simulator instance to add stations to
     * @param fileName the path to the CSV file containing station data
     * @return true if all stations were successfully read and added, false otherwise
     * @throws IllegalFileDataException if the file format is invalid
     */
    public boolean readStationsCSV(Simulator simulator, String fileName) {
        try {
            BufferedReader br = new BufferedReader(new FileReader(fileName));
            List<String> lines = br.lines().collect(Collectors.toList());
            if(lines.size() == 1) {
                String line = lines.get(0);
                if(validateStationsCSVLine(line)) {
                    String[] parts = line.split(";");
                    for(String part : parts) {
                        StationTypeEnum stationType = StationTypeEnum.getStationType(part.charAt(0));
                        if(!simulator.createStation(part, stationType)) {
                            System.out.printf("Error: Invalid station name: %s\n", part);
                            return false;
                        }
                    }
                    return true;
                } else return false;
            } else {
                throw new IllegalFileDataException("Error: Station CSV File can only have one line.");
            }
        } catch(IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Reads railway line data from a CSV file and adds them to the simulator.
     *
     * @param simulator the simulator instance to add railway lines to
     * @param filePath the path to the CSV file containing railway line data
     * @return true if all lines were successfully read and added, false otherwise
     */
    public boolean readLinesCSV(Simulator simulator, String filePath) {
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            List<String> lines = br.lines().collect(Collectors.toList());
            for (String line : lines) {
                if (validateLinesCSVLine(simulator, line)) {
                    String[] parts = line.split(";");

                    // Extract data for railway line
                    StationTypeEnum fromStationType = StationTypeEnum.getStationType(parts[0].charAt(0));
                    String fromStationName = parts[0];
                    StationTypeEnum toStationType = StationTypeEnum.getStationType(parts[1].charAt(0));
                    String toStationName = parts[1];
                    boolean isElectrified = parts[2].equals("1");
                    int distance = Integer.parseInt(parts[3]);

                    // Create the railway line
                    Station fromStation = simulator.getStation(fromStationName, fromStationType);
                    Station toStation = simulator.getStation(toStationName, toStationType);
                    RailwayLine railwayLine = new RailwayLine(fromStation, toStation, isElectrified, distance);

                    // Add the railway line to the simulator
                    simulator.addRailwayLine(railwayLine);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }

        return true;
    }

    private static int[] stopIndices; // field inside your class

    public boolean readStopStations(Simulator simulator, String filePath) {
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line = br.readLine();
            if (line == null || line.isBlank()) {
                System.out.println("Stop stations file is empty.");
                return false;
            }

            String[] stopNames = line.split(";");
            int[] indices = new int[stopNames.length];

            for (int i = 0; i < stopNames.length; i++) {
                String name = stopNames[i].trim();
                StationTypeEnum type = StationTypeEnum.getStationType(name.charAt(0));
                Station station = simulator.getStation(name, type);

                if (station == null) {
                    System.out.println("Stop station " + name + " not found in simulator.");
                    return false;
                }

                int index = simulator.getStationIndexByName(station.getName());
                if (index == -1) {
                    System.out.println("Station index for " + name + " not found.");
                    return false;
                }

                indices[i] = index;
            }

            stopIndices = indices;
            return true;

        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    public int[] getStopIndices() {
        return stopIndices;
    }
}
