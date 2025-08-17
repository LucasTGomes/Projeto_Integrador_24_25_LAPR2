package pt.ipp.isep.dei.Sprint3.domain;

import pt.ipp.isep.dei.Sprint3.domain.constants.CargoType;
import pt.ipp.isep.dei.Sprint3.domain.constants.FuelType;
import pt.ipp.isep.dei.Sprint3.domain.constants.IndustryTypeEnum;
import pt.ipp.isep.dei.Sprint3.repository.MapRepository;
import pt.ipp.isep.dei.Sprint3.repository.Repositories;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

/**
 * Defines where a Simulation takes place in. The constructor requires a valid name for the map.
 */
public class Map implements Serializable {
    private static final long serialVersionUID = 1L;
    /**
     * The unique name identifier for this map (case-sensitive)
     */
    private final String name;

    /**
     * The horizontal dimension (width) of the map in cells
     * Must be a positive integer greater than zero
     */
    private final int sizeX;

    /**
     * The vertical dimension (height) of the map in cells
     * Must be a positive integer greater than zero
     */
    private final int sizeY;

    /**
     * The scale factor representing kilometers per map cell
     * Must be a positive integer greater than zero
     */
    private final int scale;

    /**
     * A 2D array representing the grid of map cells
     * Each cell contains an {@link Element} object representing terrain or features
     * Dimensions are [sizeX][sizeY]
     */
    private final Grid cells;

    /**
     * List of scenarios associated with this map
     * Initialized empty but can be populated with {@link Scenario} objects
     */
    private List<Scenario> scenarios;

    /**
     * List of cities present on this map
     * Mutable list that can be modified after map creation
     */
    private List<City> cities;

    /**
     * List of industrial areas on this map
     * Mutable list that can be modified after map creation
     */
    private List<Industry> industries;

    /**
     * Creates a new map with specified parameters.
     *
     * @param name Map name (cannot be null or blank)
     * @param sizeX Map width in cells (must be > 0)
     * @param sizeY Map height in cells (must be > 0)
     * @param scale Kilometers per cell (must be > 0)
     * @throws NullPointerException if name is null
     * @throws IllegalArgumentException if name is blank or dimensions/scale are invalid
     */
    public Map(String name, int sizeX, int sizeY, int scale) {
        if (name == null) {
            throw new NullPointerException("Name cannot be null");
        } else if (name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be blank");
        }
        if (sizeX <= 0 || sizeY <= 0) {
            throw new IllegalArgumentException("Dimensions must be positive");
        }
        if (scale <= 0) {
            throw new IllegalArgumentException("Scale must be positive");
        }
        this.name = name;
        this.sizeX = sizeX;
        this.sizeY = sizeY;
        this.scale = scale;
        this.cells = new Grid(sizeX, sizeY);
        this.cities = new ArrayList<>();
        this.scenarios = new ArrayList<>();
        this.industries = new ArrayList<>();
    }

    // Methods related to the Map Creation

    /**
     * Retrieves the name of the map.
     *
     * @return The unique name identifier of the map.
     */
    public String getName() {
        return name;
    }

    /**
     * Retrieves the horizontal dimension of the map in number of cells.
     *
     * @return The number of columns in the map grid.
     */
    public int getSizeX() {
        return sizeX;
    }

    /**
     * Retrieves the vertical dimension of the map in number of cells.
     *
     * @return The number of rows in the map grid.
     */
    public int getSizeY() {
        return sizeY;
    }

    /**
     * Retrieves the scale of the map.
     * The scale represents how many kilometers each grid cell corresponds to.
     *
     * @return The scale in kilometers per cell.
     */
    public int getScale() { return scale; }

    /**
     * Retrieves the entire 2D grid of elements that compose the map.
     * Each cell may contain an instance of {@link Element} or be null.
     *
     * @return A two-dimensional array representing the map grid.
     */
    public Grid getCells() {
        return cells;
    }

    public Scenario createScenarioInstance() {
        return new Scenario(this.name);
    }

    /**
     * Retrieves the element located at a specific position (x, y) in the grid.
     *
     * @param x The horizontal coordinate (column index).
     * @param y The vertical coordinate (row index).
     * @return The {@link Element} at the specified position, or null if the cell is empty.
     * @throws IndexOutOfBoundsException If the coordinates are outside the grid boundaries.
     */
    public Element getAt(int x, int y) {
        checkBounds(x, y);
        return cells.get(x, y);
    }

    // vvv TEMPORARIO vvv

    public boolean addScenario(Scenario scenario) {
        if(scenario != null) {
            for(Scenario existingScenario : this.scenarios) {
                if(existingScenario.getName().equals(scenario.getName())) {
                    return false;
                }
            }
            boolean saved = scenario.saveScenario();
            if (!saved) {
                scenarios.remove(scenario);
                throw new IllegalStateException("Failed to save scenario: " + name);
            }
            this.scenarios.add(scenario);
            this.saveMap();
            return true;
        } else {
            return false;
        }
    }

    // ^^^ TEMPORARIO ^^^

    public boolean addScenario(Scenario scenario, String name, int startYear, int startBudget, String description, CargoList imports, List<CargoType> exports, CargoList supply, List<CargoType> demand, List<FuelType> allowedFuelTypes, CargoList affectedCargo) {
        if(scenario.setName(name) && scenario.setDescription(description) && scenario.setStartYear(startYear) && scenario.setStartBudget(startBudget) && scenario.setPortBehavior(imports, exports, supply, demand) && scenario.setAllowedFuelTypes(allowedFuelTypes) && scenario.setAffectedCargo(affectedCargo)) {
            for(Scenario existingScenario : this.scenarios) {
                if(existingScenario.getName().equals(scenario.getName())) {
                    return false;
                }
            }
            boolean saved = scenario.saveScenario();
            if (!saved) {
                scenarios.remove(scenario);
                throw new IllegalStateException("Failed to save scenario: " + name);
            }
            this.scenarios.add(scenario);
            this.saveMap();
            return true;
        } else {
            return false;
        }
    }

    /**
     * Returns the list of scenarios on this map.
     *
     * @return List of scenarios.
     */
    public List<Scenario> getScenarios() {
        return scenarios;
    }

    public Scenario getScenarioByName( String scenarioName) {
        try {
            for(Scenario s : this.scenarios) {
                if(s != null && s.getMapName().equals(this.name) && s.getName().equals(scenarioName)) {
                    return s;
                }
            }
            Scenario loaded = Scenario.loadScenario(this.name, scenarioName);
            if (loaded != null) {
                return loaded;
            }
            return null;
        } catch (Exception e) {
            return null;
        }
    }

    /**
     * Retrieves the list of cities present on the map.
     *
     * @return A list of {@link City} objects currently added to the map.
     */
    public List<City> getCities() {
        return cities;
    }

    /**
     * Retrieves the list of industries present on the map.
     *
     * @return A list of {@link Industry} objects currently added to the map.
     */
    public List<Industry> getIndustries() {
        return industries;
    }

    // Build a Grid

    /**
     * Places a new {@link Element} on the map at the specified coordinates (x, y).
     * The cell must be within bounds and currently empty.
     *
     * @param x The horizontal coordinate (column index) of the cell.
     * @param y The vertical coordinate (row index) of the cell.
     * @param element The {@link Element} to be placed in the cell.
     * @throws IndexOutOfBoundsException If the coordinates are outside the map boundaries.
     * @throws IllegalArgumentException If the cell at the specified location is already occupied.
     */
    public void setAt(int x, int y, Element element) {
        checkBounds(x, y);
        if (getAt(x, y) != null) {
            throw new IllegalArgumentException("Cell is not empty");
        }
        cells.add(x, y, element);
    }

    /**
     * Removes the element at the specified coordinates (x, y),
     * leaving the cell empty (null).
     *
     * @param x The horizontal coordinate (column index) of the cell.
     * @param y The vertical coordinate (row index) of the cell.
     * @throws IndexOutOfBoundsException If the coordinates are outside the map boundaries.
     */
    public void removeAt(int x, int y) {
        cells.remove(x, y);
    }

    /**
     * Checks whether the cell at the specified coordinates (x, y) is empty.
     *
     * @param x The horizontal coordinate (column index) of the cell.
     * @param y The vertical coordinate (row index) of the cell.
     * @return {@code true} if the cell is empty (null); {@code false} otherwise.
     * @throws IndexOutOfBoundsException If the coordinates are outside the map boundaries.
     */
    public boolean isEmpty(int x, int y) {
        checkBounds(x, y);
        return cells.get(x, y) == null;
    }

    /**
     * Validates whether the specified coordinates (x, y) are within the map boundaries.
     *
     * @param x The horizontal coordinate to check.
     * @param y The vertical coordinate to check.
     * @throws IndexOutOfBoundsException If the coordinates are invalid.
     */
    private void checkBounds(int x, int y) {
        if (x < 0 || x >= sizeX || y < 0 || y >= sizeY) {
            throw new IndexOutOfBoundsException(
                    String.format("Coordinates (%d,%d) out of bounds for grid %dx%d",
                            x, y, sizeX, sizeY));
        }
    }

    public boolean isWithinBounds(int x, int y) {
        return x >= 0 && x < sizeX && y >= 0 && y < sizeY;
    }

    /**
     * Sets the list of industries on the map.
     *
     * @param industries The list of industries.
     */
    public void setIndustries(List<Industry> industries) {
        this.industries = industries;
    }

    // Add a City

    /**
     * Sets the list of cities on the map.
     *
     * @param cities The list of cities.
     */
    public void setCities(List<City> cities) {
        this.cities = cities;
    }

    // Save and Load the Map
    /**
     * Saves the map to a file using object serialization.
     * The file is saved in the 'maps' directory with the map's name and a .ser extension.
     *
     * @return {@code true} if the map was saved successfully, {@code false} otherwise.
     */
    public boolean saveMap() {
        String fileName = "maps/" + name + ".ser";
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(fileName))) {
            oos.writeObject(this);
            oos.close();
            return true;
        } catch (IOException e) {
            System.out.println("Error saving map: " + e.getMessage());
            return false;
        }
    }

    /**
     * Loads a map from a file using object deserialization.
     *
     * @param fileName The name of the file (without path or extension) to load the map from.
     * @return The loaded {@link Map} object, or {@code null} if loading fails.
     */
    public static Map loadMap(String fileName) {
        String fullPath = "maps/" + fileName + ".ser";
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(fullPath))) {
            return (Map) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            return null;
        }
    }

    private boolean validateIndustry(Industry newIndustry) {
        for (Industry industry : industries) {
            if (industry.equals(newIndustry)) {
                return false;
            }
        }
        return true;
    }

    public void createIndustry(String name, CargoList supply, List<CargoType> demand,
                               CargoList cargoList, IndustryTypeEnum industryType,
                               int x, int y){
        Industry industry = new Industry(name, supply, demand, cargoList, industryType, x, y);
        if (addIndustry(industry)) {
            setAt(x, y, industry);
            boolean saved = saveMap();
            if (!saved) {
                this.industries.remove(industry);
                removeAt(x, y);
                throw new IllegalStateException("Failed to save map after adding industry: " + name);
            }
        }
    }

    public boolean addIndustry(Industry industry) {
        if (validateIndustry(industry)) {
            industries.add(industry);
            return true;
        }
        return false;
    }

    public void createCity(String name, int x, int y, int numHouseBlocks) {
        City city = new City(name, x, y, numHouseBlocks);
        if (addCity(city)) {
            setAt(x, y, city);
            city.placeHouseBlocksAutomatically(this);
            boolean saved = this.saveMap();
            if (!saved) {
                this.cities.remove(city);
                removeAt(x, y);
                throw new IllegalStateException("Failed to save map after adding city: " + name);
            }
        }
    }


    public void createCity(String name, int x, int y) {
        City city = new City(name, x, y);
        if (addCity(city)) {
            setAt(x, y, city);
            city.placeHouseBlocksAutomatically(this);
            boolean saved = saveMap();
            if (!saved) {
                this.cities.remove(city);
                removeAt(x, y);
                throw new IllegalStateException("Failed to save map after adding city: " + name);
            }
        }
    }


    public boolean addCity(City city) {
        if (validateCity(city)) {
            cities.add(city);
            return true;
        }
        return false;
    }


    private boolean validateCity(City newCity) {
        for (City city : cities) {
            if (city.getX() == newCity.getX() && city.getY() == newCity.getY())
                return false;
            if (city.getName().equalsIgnoreCase(newCity.getName()))
                return false;
        }
        return true;
    }


    public void removeCity(City city) {
        this.cities.remove(city);
        removeAt(city.getX(), city.getY());


    }

    /**
     * Returns a formatted string with the map's name, dimensions, and scale.
     */
    @Override
    public String toString() {
        return String.format("Map Name: %s\n Width (Columns): %d (Real Dimensions: %d km)\n Height (Rows): %d (Real Dimensions: %d km)\n Scale: 1 cell represents %d km", name, sizeX,(sizeX * scale), sizeY, (sizeY * scale), scale);
    }
}