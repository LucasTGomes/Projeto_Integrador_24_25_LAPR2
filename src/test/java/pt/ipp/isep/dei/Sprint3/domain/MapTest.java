package pt.ipp.isep.dei.Sprint3.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pt.ipp.isep.dei.Sprint3.domain.constants.CargoType;
import pt.ipp.isep.dei.Sprint3.domain.constants.IndustryTypeEnum;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MapTest {
    private Map map;

    @BeforeEach
    void setUp() {
        map = new Map("TestMap", 20, 20, 10);
    }

    @Test
    void testConstructorValidParameters() {
        assertEquals("TestMap", map.getName());
        assertEquals(20, map.getSizeX());
        assertEquals(20, map.getSizeY());
        assertEquals(10, map.getScale());
        assertNotNull(map.getCells());
        assertTrue(map.getCities().isEmpty());
        assertTrue(map.getIndustries().isEmpty());
        assertTrue(map.getScenarios().isEmpty());
    }

    @Test
    void testConstructorInvalidParameters() {
        assertThrows(NullPointerException.class, () -> new Map(null, 10, 10, 1));
        assertThrows(IllegalArgumentException.class, () -> new Map("", 10, 10, 1));
        assertThrows(IllegalArgumentException.class, () -> new Map("Test", 0, 10, 1));
        assertThrows(IllegalArgumentException.class, () -> new Map("Test", 10, -1, 1));
        assertThrows(IllegalArgumentException.class, () -> new Map("Test", 10, 10, 0));
    }

    @Test
    void testCreateCityWithAutoBlocks() {
        map.createCity("TestCity", 5, 5);
        assertEquals(1, map.getCities().size());
        City city = map.getCities().get(0);
        assertEquals("TestCity", city.getName());
        assertEquals(5, city.getNumHouseBlock());
        assertEquals(city, map.getAt(5, 5));
        assertEquals(5, city.getHouseBlockPositions().size());
    }

    @Test
    void testCreateCityWithManualBlocks() {
        map.createCity("ManualCity", 3, 3, 8);
        assertEquals(1, map.getCities().size());
        City city = map.getCities().get(0);
        assertEquals("ManualCity", city.getName());
        assertEquals(8, city.getNumHouseBlock());
        assertEquals(city, map.getAt(3, 3));
    }

    @Test
    void testCreateIndustry() {
        CargoList supply = new CargoList();
        supply.add(new Cargo(CargoType.AUTOS, 10));
        List<CargoType> demand = Arrays.asList(CargoType.MAIL, CargoType.AUTOS);
        CargoList cargoList = new CargoList();
        map.createIndustry("TestIndustry", supply, demand, cargoList, IndustryTypeEnum.PRIMARY, 3, 3);
        assertEquals(1, map.getIndustries().size());
        Industry industry = map.getIndustries().get(0);
        assertEquals("TestIndustry", industry.getName());
        assertEquals(industry, map.getAt(3, 3));
    }

    @Test
    void testAddCityDuplicateName() {
        map.createCity("TestCity", 5, 5);
        City duplicateCity = new City("TestCity", 6, 6);
        assertFalse(map.addCity(duplicateCity));
        assertEquals(1, map.getCities().size());
    }

    @Test
    void testAddCityDuplicatePosition() {
        map.createCity("TestCity", 5, 5);
        City duplicateCity = new City("OtherCity", 5, 5);
        assertFalse(map.addCity(duplicateCity));
        assertEquals(1, map.getCities().size());
    }

    @Test
    void testRemoveCity() {
        map.createCity("TestCity", 5, 5);
        City city = map.getCities().get(0);
        map.removeCity(city);
        assertTrue(map.getCities().isEmpty());
        assertNull(map.getAt(5, 5));
    }

    @Test
    void testIsEmptyAndSetAt() {
        assertTrue(map.isEmpty(1, 1));
        City city = new City("TestCity", 1, 1);
        map.setAt(1, 1, city);
        assertFalse(map.isEmpty(1, 1));
        assertThrows(IllegalArgumentException.class, () -> map.setAt(1, 1, new City("OtherCity", 1, 1)));
    }

    @Test
    void testCheckBounds() {
        assertThrows(IndexOutOfBoundsException.class, () -> map.getAt(-1, 5));
        assertThrows(IndexOutOfBoundsException.class, () -> map.getAt(20, 5));
        assertThrows(IndexOutOfBoundsException.class, () -> map.getAt(5, -1));
        assertThrows(IndexOutOfBoundsException.class, () -> map.getAt(5, 20));
    }
}
