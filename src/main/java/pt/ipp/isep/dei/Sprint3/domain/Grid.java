package pt.ipp.isep.dei.Sprint3.domain;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Grid implements Serializable {
    private static final long serialVersionUID = 1L;
    private Element[][] grid;

    public Grid(int sizeX, int sizeY) {
        if(sizeX <= 0 || sizeY <= 0) {
            throw new IllegalArgumentException("Dimensions must be positive");
        }
        this.grid = new Element[sizeX][sizeY];
    }

    public Grid cloneGridAndElements(Scenario scenario) {
        Grid newGrid = new Grid(this.grid.length, this.grid[0].length);
        for(int i = 0; i < this.grid.length; i++) {
            for(int j = 0; j < this.grid[i].length; j++) {
                if(this.grid[i][j] != null) {
                    Element element;
                    CargoList scenarioAffectedCargo = new CargoList();
                    if(this.grid[i][j] instanceof City) {
                        City city = (City) this.grid[i][j];
                        element = new City(city);
                        city.changeSupply(scenarioAffectedCargo);
                    } else if(this.grid[i][j] instanceof Industry) {
                        Industry industry = (Industry) this.grid[i][j];
                        element = new Industry(industry);
                        industry.changeSupply(scenarioAffectedCargo);
                    } else if(this.grid[i][j] instanceof Port) {
                        Port port = (Port) this.grid[i][j];
                        element = new Port(port, scenario);
                        port.changeSupply(scenarioAffectedCargo);
                        port.changeImports(scenarioAffectedCargo);
                    } else {
                        element = this.grid[i][j];
                    }
                    newGrid.add(i, j, element);
                }
            }
        }
        return newGrid;
    }

    private Element[][] getGrid() {
        return this.grid;
    }

    public Element get(int posX, int posY) {
        return this.grid[posY][posX];
    }

    public boolean add(int posX, int posY, Element element) {
        if(posX < 0 || posX >= grid.length || posY < 0 || posY >= grid[0].length || element == null) {
            return false;
        }
        this.grid[posY][posX] = element;
        return true;
    }

    public boolean remove(int posX, int posY) {
        if(posX <= 0 || posX > grid.length || posY <= 0 || posY > grid[0].length) {
            return false;
        }
        this.grid[posY][posX] = null;
        return true;
    }

    public int getSizeX() {
        return this.grid[0].length;
    }

    public int getSizeY() {
        return this.grid.length;
    }

    public List<CargoGenerator> getCargoGenerators() {
        List<CargoGenerator> cargoGenerators = new ArrayList<>();
        for(int i = 0; i < grid.length; i++) {
            for(int j = 0; j < grid[i].length; j++) {
                if(grid[i][j] instanceof CargoGenerator) {
                    cargoGenerators.add((CargoGenerator) grid[i][j]);
                }
            }
        }
        return cargoGenerators;
    }
}
