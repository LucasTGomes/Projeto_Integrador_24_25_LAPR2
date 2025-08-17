package pt.ipp.isep.dei.Sprint3.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pt.ipp.isep.dei.Sprint3.domain.constants.CargoType;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

public class CityTest {
    private City city;
    private Map map;

    @BeforeEach
    void setUp() {
        city = new City("TestCity", 5, 5);
        map = new Map("TestMap", 10, 10, 1);
    }

    @Test
    void testConstructorWithAutoBlocks() {
        assertEquals("TestCity", city.getName());
        assertEquals(5, city.getNumHouseBlock());
        assertEquals(5, city.getX());
        assertEquals(5, city.getY());
    }

    @Test
    void testConstructorWithManualBlocks() {
        City manualCity = new City("ManualCity", 3, 3, 10);
        assertEquals("ManualCity", manualCity.getName());
        assertEquals(10, manualCity.getNumHouseBlock());
        assertEquals(3, manualCity.getX());
        assertEquals(3, manualCity.getY());
    }

    @Test
    void testConstructorNullNameThrowsException() {
        assertThrows(NullPointerException.class, () -> new City(null, 0, 0));
    }

    @Test
    void testCopyConstructor() {
        City original = new City("Original", 2, 2, 8);
        City copy = new City(original);
        assertEquals(original.getName(), copy.getName());
        assertEquals(original.getNumHouseBlock(), copy.getNumHouseBlock());
        assertEquals(original.getX(), copy.getX());
        assertEquals(original.getY(), copy.getY());
        assertNotSame(original.getSupply(), copy.getSupply());
    }

    @Test
    void testGetDemand() {
        List<CargoType> demand = city.getDemand();
        assertEquals(2, demand.size());
        assertTrue(demand.contains(CargoType.PASSENGERS));
        assertTrue(demand.contains(CargoType.MAIL));
    }

    @Test
    void testChangeSupply() {
        CargoList scenarioAffectedCargo = new CargoList();
        scenarioAffectedCargo.add(new Cargo(CargoType.PASSENGERS, 10));
        scenarioAffectedCargo.add(new Cargo(CargoType.MAIL, 5));
        city.changeSupply(scenarioAffectedCargo);
        CargoList supply = city.getSupply();
        List<Cargo> cargoList = supply.toList();
        assertEquals(50, cargoList.stream()
                .filter(c -> c.getCargoType() == CargoType.PASSENGERS)
                .findFirst().get().getQuantity()); // 10 * 5 blocks
        assertEquals(25, cargoList.stream()
                .filter(c -> c.getCargoType() == CargoType.MAIL)
                .findFirst().get().getQuantity()); // 5 * 5 blocks
    }

    @Test
    void testPlaceHouseBlocksAutomatically() {
        // Place city on map to allow house block placement
        map.setAt(5, 5, city);
        int placed = city.placeHouseBlocksAutomatically(map);
        assertEquals(5, placed);
        assertEquals(5, city.getHouseBlockPositions().size());
        for (City.Coord coord : city.getHouseBlockPositions()) {
            assertTrue(map.isWithinBounds(coord.x, coord.y));
            assertEquals(city, map.getAt(coord.x, coord.y));
        }
    }

    @Test
    void testEqualsAndHashCode() {
        City city1 = new City("CityA", 1, 1, 5);
        City city2 = new City("CityA", 2, 2, 5);
        City city3 = new City("CityB", 1, 1, 5);
        assertEquals(city1, city2);
        assertNotEquals(city1, city3);
        assertEquals(city1.hashCode(), city2.hashCode());
        assertNotEquals(city1.hashCode(), city3.hashCode());
    }
}