package pt.ipp.isep.dei.Sprint3.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pt.ipp.isep.dei.Sprint3.domain.constants.CargoType;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class GridTest {
    private Grid grid;
    private City city;

    @BeforeEach
    void setUp() {
        grid = new Grid(10, 10);
        city = new City("TestCity", 2, 2);
    }

    @Test
    void testConstructorInvalidDimensions() {
        assertThrows(IllegalArgumentException.class, () -> new Grid(0, 5));
        assertThrows(IllegalArgumentException.class, () -> new Grid(5, -1));
    }

    @Test
    void testAddAndGetElement() {
        assertTrue(grid.add(2, 2, city));
        assertEquals(city, grid.get(2, 2));
    }

    @Test
    void testAddInvalidPosition() {
        assertFalse(grid.add(-1, 2, city));
        assertFalse(grid.add(10, 2, city));
        assertFalse(grid.add(2, -1, city));
        assertFalse(grid.add(2, 10, city));
        assertFalse(grid.add(2, 2, null));
    }

    @Test
    void testRemoveElement() {
        grid.add(2, 2, city);
        assertTrue(grid.remove(2, 2));
        assertNull(grid.get(2, 2));
    }

    @Test
    void testCloneGridAndElements() {
        grid.add(2, 2, city);
        Grid clonedGrid = grid.cloneGridAndElements(new Scenario("TestMap"));
        assertNotSame(grid, clonedGrid);
        assertEquals(10, clonedGrid.getSizeX());
        assertEquals(10, clonedGrid.getSizeY());
        City clonedCity = (City) clonedGrid.get(2, 2);
        assertNotNull(clonedCity);
        assertEquals(city.getName(), clonedCity.getName());
        assertEquals(city.getNumHouseBlock(), clonedCity.getNumHouseBlock());
    }

    @Test
    void testGetCargoGenerators() {
        grid.add(2, 2, city);
        List<CargoGenerator> generators = grid.getCargoGenerators();
        assertEquals(1, generators.size());
        assertEquals(city, generators.get(0));
    }
}