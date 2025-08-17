package pt.ipp.isep.dei.Sprint3.domain;

import pt.ipp.isep.dei.Sprint3.domain.constants.*;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Scenario implements Serializable {
    private static final long serialVersionUID = 1L;
    private String name;
    private String description;
    private final String mapName;
    private int startBudget;
    private int startYear;
    private PortBehavior portBehavior;
    private List<FuelType> allowedFuelTypes;
    private CargoList affectedCargo;
    private List<Simulator> simulators;

    public Scenario(String mapName) {
        if(mapName == null) {
            throw new NullPointerException("Map name cannot be null");
        } else if(mapName.isBlank()) {
            throw new IllegalArgumentException("Map name cannot be blank");
        }
        this.mapName = mapName;
        this.name = null;
        this.description = null;
        this.startYear = -1;
        this.startBudget = -1;
        this.portBehavior = null;
        this.allowedFuelTypes = null;
        this.affectedCargo = null;
        this.simulators = new ArrayList<>();
    }

    public Scenario(String name, String mapName, int startYear, int startBudget, String description, CargoList portImports, List<CargoType> portExports, CargoList portSupply, List<CargoType> portDemand, List<FuelType> allowedFuelTypes, CargoList affectedCargo) {
        if(name == null) {
            throw new NullPointerException("Name cannot be null.");
        } else if(name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be blank.");
        }
        if(mapName == null) {
            throw new NullPointerException("Map name cannot be null");
        } else if(mapName.isBlank()) {
            throw new IllegalArgumentException("Map name cannot be blank.");
        }
        if(startYear < 0) {
            throw new IllegalArgumentException("Start year cannot be negative");
        }
        if(startBudget < 0) {
            throw new IllegalArgumentException("Start budget cannot be negative");
        }
        if(portImports == null) {
            throw new NullPointerException("Port imports list cannot be null");
        }
        if(portExports == null) {
            throw new NullPointerException("Port exports list cannot be null");
        } else {
            for(CargoType cargoType : portExports) {
                if(cargoType == null) {
                    throw new NullPointerException("Port export cargo cannot be null");
                }
            }
        }
        if(portSupply == null) {
            throw new NullPointerException("Port supply list cannot be null");
        }
        if(portDemand == null) {
            throw new NullPointerException("Port demand list cannot be null");
        } else {
            for(CargoType cargoType : portDemand) {
                if(cargoType == null) {
                    throw new NullPointerException("Port demand cargo cannot be null");
                }
            }
        }
        if(allowedFuelTypes != null) {
            for(FuelType fuelType : allowedFuelTypes) {
                if(fuelType == null) {
                    throw new NullPointerException("Fuel type cannot be null");
                }
            }
        }
        if(affectedCargo == null) {
            throw new NullPointerException("Redefined generation cargo list cannot be null");
        }
        this.name = name;
        this.mapName = mapName;
        this.description = description;
        this.startBudget = startBudget;
        this.startYear = startYear;
        this.portBehavior = new PortBehavior(portImports, portExports, portSupply, portDemand);
        this.allowedFuelTypes = allowedFuelTypes;
        this.affectedCargo = affectedCargo;
        this.simulators = new ArrayList<>();
    }

    public String getName() {
        return this.name;
    }

    public String getMapName() {
        return this.mapName;
    }

    public String getDescription() {
        return this.description;
    }

    public PortBehavior getPortBehavior() {
        return this.portBehavior;
    }

    public List<FuelType> getAllowedFuelTypes() {
        return this.allowedFuelTypes;
    }

    public CargoList getAffectedCargo() {
        return this.affectedCargo;
    }

    public int getStartYear() {
        return this.startYear;
    }

    public List<Simulator> getSimulators() {
        return simulators;
    }

    public int getStartBudget() {
        return this.startBudget;
    }

    public boolean setName(String name) {
        if(this.name == null) {
            if(name == null || name.isBlank()) {
                return false;
            }
            this.name = name;
            return true;
        } else {
            return false;
        }
    }

    public boolean setDescription(String description) {
        if(this.description == null) {
            if(description == null || description.isBlank()) {
                return false;
            }
            this.description = description;
            return true;
        } else {
            return false;
        }
    }

    public boolean setStartBudget(int startBudget) {
        if(this.startBudget == -1) {
            this.startBudget = startBudget;
            return true;
        } else {
            return false;
        }
    }

    public boolean setStartYear(int startYear) {
        if(this.startYear == -1) {
            if(startYear >= 1804 && startYear <= 2025) {
                this.startYear = startYear;
                return true;
            } else {
                return false;
            }
        } else {
            return false;
        }
    }

    public boolean setPortBehavior(CargoList imports, List<CargoType> exports, CargoList supply, List<CargoType> demand) {
        if(this.portBehavior != null || imports == null || exports == null || supply == null || demand == null) {
            return false;
        } else {
            for(Cargo cargo : imports.toList()) {
                if(cargo == null) {
                    return false;
                }
            }
            for(CargoType cargoType : exports) {
                if(cargoType == null) {
                    return false;
                }
            }
            for(Cargo cargo : supply.toList()) {
                if(cargo == null) {
                    return false;
                }
            }
            for(CargoType cargoType : demand) {
                if(cargoType == null) {
                    return false;
                }
            }
        }
        this.portBehavior = new PortBehavior(imports, exports, supply, demand);
        return true;
    }

    public boolean setAllowedFuelTypes(List<FuelType> allowedFuelTypes) {
        if(this.allowedFuelTypes == null) {
            if(allowedFuelTypes == null) {
                return false;
            } else {
                for(FuelType fuelType : allowedFuelTypes) {
                    if(fuelType == null) {
                        return false;
                    }
                }
            }
            this.allowedFuelTypes = allowedFuelTypes;
            return true;
        } else {
            return false;
        }
    }

    public boolean setAffectedCargo(CargoList affectedCargo) {
        if(this.affectedCargo == null) {
            if(affectedCargo == null) {
                return false;
            } else {
                for(Cargo cargo : affectedCargo.toList()) {
                    if(cargo == null) {
                        return false;
                    }
                }
            }
            this.affectedCargo = affectedCargo;
            return true;
        } else {
            return false;
        }
    }

    public Cargo createCargo(CargoType cargoType, int frequency) {
        if(cargoType == null) {
            throw new NullPointerException("Cargo type cannot be null");
        }
        if(frequency < 1 || frequency > 50) {
            throw new IllegalArgumentException("Cargo generation frequency must be between 1 and 50");
        }
        return new Cargo(cargoType, frequency);
    }

    public List<LocomotiveEnum> getAvailableLocomotives() {
        List<LocomotiveEnum> availableLocomotives = new ArrayList<>();
        for(LocomotiveEnum locomotive : LocomotiveEnum.values()) {
            if(this.allowedFuelTypes.contains(locomotive.getFuelType())) {
                availableLocomotives.add(locomotive);
            }
        }
        return availableLocomotives;
    }

    public LocomotiveEnum getLocomotiveByName(String locomotiveName) {
        List<LocomotiveEnum> availableLocomotives = this.getAvailableLocomotives();
        for(LocomotiveEnum locomotive : availableLocomotives) {
            if(locomotive.getType().equals(locomotiveName)) {
                return locomotive;
            }
        }
        return null;
    }

    /**
     * Creates and adds a simulator to the scenario.
     *
     * @param map            the map for the simulator
     * @return the created simulator
     */
    public Simulator createSimulator(Map map, Scenario scenario) {
        Simulator simulator = new Simulator(map, scenario );
        addSimulator(simulator);
        return simulator;
    }

    public void addSimulator(Simulator simulator) {
        if (simulator != null) {
            simulators.add(simulator);
        }
    }

    /**
     * Gets the active simulator for the scenario.
     *
     * @return the first simulator in the list
     * @throws IllegalStateException if no simulators exist
     */
    public Simulator getSimulator() {
        if (simulators.isEmpty()) {
            throw new IllegalStateException("No simulator available for this scenario");
        }
        return simulators.get(0);
    }

    // Save and Load Scenario
    /**
     * Saves the scenario to a file using object serialization.
     * The file is saved in a directory structure: 'scenarios/{mapName}/{scenarioName}.ser'.
     *
     * @return true if the scenario was saved successfully, false otherwise
     */
    public boolean saveScenario() {
        if (name == null || name.isBlank()) {
            return false;
        }
        if (mapName == null || mapName.isBlank()) {
            return false;
        }
        File scenariosDir = new File("scenarios/" + mapName);
        if (!scenariosDir.exists()) {
            boolean created = scenariosDir.mkdirs();
            if (!created) {
                return false;
            }
        }
        String fileName = "scenarios/" + mapName + "/" + name + ".ser";
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(fileName))) {
            oos.writeObject(this);
            return true;
        } catch (IOException e) {
            return false;
        }
    }

    /**
     * Loads a scenario from a file using object deserialization.
     *
     * @param mapName   the name of the map associated with the scenario
     * @param scenarioName the name of the scenario to load
     * @return the loaded Scenario object, or null if loading fails
     * @throws IOException if an I/O error occurs or the file does not exist
     * @throws ClassNotFoundException if the class of the serialized object cannot be found
     */
    public static Scenario loadScenario(String mapName, String scenarioName) throws IOException, ClassNotFoundException {
        if (mapName == null || mapName.isBlank() || scenarioName == null || scenarioName.isBlank()) {
            throw new IllegalArgumentException("Map name and scenario name must not be null or blank");
        }
        String fullPath = "scenarios/" + mapName + "/" + scenarioName + ".ser";
        File file = new File(fullPath);
        if (!file.exists()) {
            throw new IOException("Scenario file '" + scenarioName + "' for map '" + mapName + "' not found");
        }
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(fullPath))) {
            return (Scenario) ois.readObject();
        }
    }
}
