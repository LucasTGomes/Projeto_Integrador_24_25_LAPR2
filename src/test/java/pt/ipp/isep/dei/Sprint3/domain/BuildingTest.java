package pt.ipp.isep.dei.Sprint3.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pt.ipp.isep.dei.Sprint3.domain.constants.BuildingTypeEnum;

import static org.junit.jupiter.api.Assertions.*;

public class BuildingTest {

    private Building building;

    @BeforeEach
    void setUp() {
        building = new Building(BuildingTypeEnum.Telegraph);
    }

    @Test
    void testConstructorWithValidType() {
        assertEquals("Telegraph", building.getName());
        assertEquals(BuildingTypeEnum.Telegraph, building.getType());
        assertEquals(1850, building.getAvailableFromYear());
    }

    @Test
    void testConstructorWithNullType() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            new Building(null);
        });
        assertEquals("Building type cannot be null", exception.getMessage());
    }

    @Test
    void testGetName() {
        assertEquals("Telegraph", building.getName());
        Building hotel = new Building(BuildingTypeEnum.Hotel_Large);
        assertEquals("Large Hotel", hotel.getName());
    }

    @Test
    void testGetType() {
        assertEquals(BuildingTypeEnum.Telegraph, building.getType());
        Building cafe = new Building(BuildingTypeEnum.Cafe_Small);
        assertEquals(BuildingTypeEnum.Cafe_Small, cafe.getType());
    }

    @Test
    void testGetAvailableFromYear() {
        assertEquals(1850, building.getAvailableFromYear());
        Building silo = new Building(BuildingTypeEnum.Silo);
        assertEquals(1550, silo.getAvailableFromYear());
    }

    @Test
    void testIsAvailable() {
        assertTrue(building.isAvailable(1850));
        assertTrue(building.isAvailable(1900));
        assertFalse(building.isAvailable(1849));
    }

    @Test
    void testEqualsSameObject() {
        assertTrue(building.equals(building));
    }

    @Test
    void testEqualsSameType() {
        Building anotherTelegraph = new Building(BuildingTypeEnum.Telegraph);
        assertTrue(building.equals(anotherTelegraph));
    }

    @Test
    void testEqualsDifferentType() {
        Building hotel = new Building(BuildingTypeEnum.Hotel_Small);
        assertFalse(building.equals(hotel));
    }

    @Test
    void testEqualsDifferentClass() {
        assertFalse(building.equals(new Object()));
    }

    @Test
    void testEqualsNull() {
        assertFalse(building.equals(null));
    }

    @Test
    void testHashCodeSameType() {
        Building anotherTelegraph = new Building(BuildingTypeEnum.Telegraph);
        assertEquals(building.hashCode(), anotherTelegraph.hashCode());
    }

    @Test
    void testHashCodeDifferentType() {
        Building hotel = new Building(BuildingTypeEnum.Hotel_Small);
        assertNotEquals(building.hashCode(), hotel.hashCode());
    }

    @Test
    void testToString() {
        String expected = "Station Building:\n Name: Telegraph\n Type: Telegraph\n Available Year: 1850";
        assertEquals(expected, building.toString());
    }

    @Test
    void testSerialization() throws Exception {
        Building original = new Building(BuildingTypeEnum.Cafe_Large);
        java.io.ByteArrayOutputStream bos = new java.io.ByteArrayOutputStream();
        java.io.ObjectOutputStream oos = new java.io.ObjectOutputStream(bos);
        oos.writeObject(original);
        oos.flush();
        oos.close();

        java.io.ByteArrayInputStream bis = new java.io.ByteArrayInputStream(bos.toByteArray());
        java.io.ObjectInputStream ois = new java.io.ObjectInputStream(bis);
        Building deserialized = (Building) ois.readObject();

        assertEquals(original.getName(), deserialized.getName());
        assertEquals(original.getType(), deserialized.getType());
        assertEquals(original.getAvailableFromYear(), deserialized.getAvailableFromYear());
    }

    @Test
    void testMultipleBuildingTypes() {
        Building[] buildings = {
                new Building(BuildingTypeEnum.Building),
                new Building(BuildingTypeEnum.Telephone),
                new Building(BuildingTypeEnum.Cafe_Small),
                new Building(BuildingTypeEnum.Silo)
        };

        String[] expectedNames = {"Building", "Telephone", "Small Cafe", "Silo"};
        int[] expectedYears = {0, 1900, 1845, 1550};

        for (int i = 0; i < buildings.length; i++) {
            assertEquals(expectedNames[i], buildings[i].getName());
            assertEquals(expectedYears[i], buildings[i].getAvailableFromYear());
        }
    }
}