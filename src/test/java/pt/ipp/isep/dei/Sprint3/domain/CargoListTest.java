package pt.ipp.isep.dei.Sprint3.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pt.ipp.isep.dei.Sprint3.domain.constants.CargoType;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class CargoListTest {

    private CargoList cargoList;
    private Cargo coalCargo;
    private Cargo steelCargo;

    @BeforeEach
    void setUp() {
        cargoList = new CargoList();
        coalCargo = new Cargo(CargoType.COAL, 100);
        steelCargo = new Cargo(CargoType.STEEL, 50);
    }

    @Test
    void testDefaultConstructor() {
        assertNotNull(cargoList.toList());
        assertTrue(cargoList.isEmpty());
        assertEquals(0, cargoList.size());
    }

    @Test
    void testArrayConstructor() {
        Cargo[] cargos = {coalCargo, steelCargo};
        CargoList list = new CargoList(cargos);
        assertEquals(2, list.size());
        assertTrue(list.toList().contains(coalCargo));
        assertTrue(list.toList().contains(steelCargo));
    }

    @Test
    void testAddCargoTypeAndFrequencyValid() {
        assertTrue(cargoList.add(CargoType.COAL, 50));
        assertEquals(1, cargoList.size());
        assertEquals(50, cargoList.toList().get(0).getQuantity());
        assertEquals(CargoType.COAL, cargoList.toList().get(0).getCargoType());
    }

    @Test
    void testAddCargoTypeAndFrequencyInvalid() {
        assertFalse(cargoList.add(CargoType.COAL, 0));
        assertFalse(cargoList.add(CargoType.COAL, 101));
        assertFalse(cargoList.add(null, 50));
        assertTrue(cargoList.isEmpty());
    }

    @Test
    void testAddCargoValid() {
        assertTrue(cargoList.add(coalCargo));
        assertEquals(1, cargoList.size());
        assertTrue(cargoList.toList().contains(coalCargo));
    }

    @Test
    void testAddCargoNull() {
        assertFalse(cargoList.add((Cargo) null));
        assertTrue(cargoList.isEmpty());
    }

    @Test
    void testAddCargoListValid() {
        CargoList otherList = new CargoList();
        otherList.add(coalCargo);
        otherList.add(steelCargo);
        assertTrue(cargoList.add(otherList));
        assertEquals(2, cargoList.size());
        assertTrue(cargoList.toList().contains(coalCargo));
        assertTrue(cargoList.toList().contains(steelCargo));
    }

    @Test
    void testAddCargoListNull() {
        assertFalse(cargoList.add((CargoList) null));
        assertTrue(cargoList.isEmpty());
    }

    @Test
    void testIncreaseCargoNewType() {
        cargoList.increase(coalCargo);
        assertEquals(1, cargoList.size());
        assertEquals(100, cargoList.toList().get(0).getQuantity());
        assertEquals(CargoType.COAL, cargoList.toList().get(0).getCargoType());
    }

    @Test
    void testIncreaseCargoExistingType() {
        cargoList.add(coalCargo);
        Cargo moreCoal = new Cargo(CargoType.COAL, 50);
        cargoList.increase(moreCoal);
        assertEquals(1, cargoList.size());
        assertEquals(150, cargoList.toList().get(0).getQuantity());
    }

    @Test
    void testIncreaseCargoNull() {
        cargoList.increase((Cargo) null);
        assertTrue(cargoList.isEmpty());
    }

    @Test
    void testIncreaseCargoList() {
        CargoList otherList = new CargoList();
        otherList.add(coalCargo);
        otherList.add(steelCargo);
        cargoList.add(coalCargo);
        cargoList.increase(otherList);
        assertEquals(2, cargoList.size());
        assertEquals(200, cargoList.toList().get(0).getQuantity()); // COAL: 100 + 100
        assertEquals(50, cargoList.toList().get(1).getQuantity());  // STEEL: 50
    }

    @Test
    void testIncreaseCargoListNull() {
        cargoList.increase((CargoList) null);
        assertTrue(cargoList.isEmpty());
    }

    @Test
    void testIncreaseAll() {
        cargoList.add(coalCargo);
        cargoList.add(steelCargo);
        cargoList.increaseAll(20);
        assertEquals(120, cargoList.toList().get(0).getQuantity());
        assertEquals(70, cargoList.toList().get(1).getQuantity());
    }

    @Test
    void testDecreaseAll() {
        cargoList.add(coalCargo);
        cargoList.add(steelCargo);
        cargoList.decreaseAll(30);
        assertEquals(70, cargoList.toList().get(0).getQuantity());
        assertEquals(20, cargoList.toList().get(1).getQuantity());
    }

    @Test
    void testChangeQuantity() {
        cargoList.add(coalCargo);
        cargoList.changeQuantity(CargoType.COAL, 200);
        assertEquals(200, cargoList.toList().get(0).getQuantity());
    }

    @Test
    void testChangeQuantityNonExistent() {
        cargoList.add(coalCargo);
        cargoList.changeQuantity(CargoType.STEEL, 100);
        assertEquals(1, cargoList.size()); // No change, STEEL not in list
        assertEquals(100, cargoList.toList().get(0).getQuantity());
    }

    @Test
    void testGetLowestQuantity() {
        cargoList.add(coalCargo);
        cargoList.add(steelCargo);
        assertEquals(50, cargoList.getLowestQuantity());
    }

    @Test
    void testGetLowestQuantityEmpty() {
        assertEquals(-1, cargoList.getLowestQuantity());
    }

    @Test
    void testSize() {
        assertEquals(0, cargoList.size());
        cargoList.add(coalCargo);
        assertEquals(1, cargoList.size());
    }

    @Test
    void testCargoSize() {
        cargoList.add(coalCargo);
        cargoList.add(steelCargo);
        assertEquals(150, cargoList.cargoSize());
    }

    @Test
    void testCargoSizeEmpty() {
        assertEquals(0, cargoList.cargoSize());
    }

    @Test
    void testIsEmpty() {
        assertTrue(cargoList.isEmpty());
        cargoList.add(coalCargo);
        assertFalse(cargoList.isEmpty());
    }

    @Test
    void testCloneList() {
        cargoList.add(coalCargo);
        cargoList.add(steelCargo);
        CargoList cloned = cargoList.cloneList();
        assertEquals(cargoList.size(), cloned.size());
        assertEquals(cargoList.cargoSize(), cloned.cargoSize());
        assertNotSame(cargoList.toList(), cloned.toList());
    }

    @Test
    void testEmptyCargo() {
        cargoList.add(coalCargo);
        cargoList.add(steelCargo);
        cargoList.emptyCargo();
        assertEquals(0, cargoList.cargoSize());
        assertEquals(2, cargoList.size());
    }

    @Test
    void testToList() {
        cargoList.add(coalCargo);
        List<Cargo> list = cargoList.toList();
        assertEquals(1, list.size());
        assertTrue(list.contains(coalCargo));
    }

    @Test
    void testContainsCargo() {
        cargoList.add(coalCargo);
        cargoList.add(steelCargo);
        List<CargoType> demand = Arrays.asList(CargoType.COAL, CargoType.STEEL);
        assertTrue(cargoList.containsCargo(demand));
    }

    @Test
    void testContainsCargoWithZeroQuantity() {
        cargoList.add(new Cargo(CargoType.COAL, 0));
        List<CargoType> demand = Arrays.asList(CargoType.COAL);
        assertFalse(cargoList.containsCargo(demand));
    }

    @Test
    void testContainsCargoMissingType() {
        cargoList.add(coalCargo);
        List<CargoType> demand = Arrays.asList(CargoType.COAL, CargoType.PASSENGERS);
        assertFalse(cargoList.containsCargo(demand));
    }

    @Test
    void testToString() {
        cargoList.add(coalCargo);
        cargoList.add(steelCargo);
        String expected = "(100) Coal, (50) Steel";
        assertEquals(expected, cargoList.toString());
    }

    @Test
    void testToStringEmpty() {
        assertEquals("", cargoList.toString());
    }

    @Test
    void testSerialization() throws Exception {
        cargoList.add(coalCargo);
        cargoList.add(steelCargo);
        ByteArrayOutputStream bos = new ByteArrayOutputStream();
        ObjectOutputStream oos = new ObjectOutputStream(bos);
        oos.writeObject(cargoList);
        oos.flush();
        oos.close();

        ByteArrayInputStream bis = new ByteArrayInputStream(bos.toByteArray());
        ObjectInputStream ois = new ObjectInputStream(bis);
        CargoList deserialized = (CargoList) ois.readObject();

        assertEquals(cargoList.size(), deserialized.size());
        assertEquals(cargoList.cargoSize(), deserialized.cargoSize());
        assertEquals(cargoList.toString(), deserialized.toString());
    }
}