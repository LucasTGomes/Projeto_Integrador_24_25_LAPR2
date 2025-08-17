package pt.ipp.isep.dei.Sprint3.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pt.ipp.isep.dei.Sprint3.domain.constants.CargoType;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

import static org.junit.jupiter.api.Assertions.*;

public class CargoTest {

    private Cargo cargo;

    @BeforeEach
    void setUp() {
        // Initialize a Cargo object with COAL type and quantity 100 for general tests
        cargo = new Cargo(CargoType.COAL, 100);
    }

    @Test
    void testConstructorWithValidParameters() {
        assertEquals(CargoType.COAL, cargo.getCargoType());
        assertEquals(100, cargo.getQuantity());
    }

    @Test
    void testConstructorWithNullCargoType() {
        Exception exception = assertThrows(NullPointerException.class, () -> {
            new Cargo(null, 50);
        });
        assertNotNull(exception);
    }

    @Test
    void testConstructorWithNegativeQuantity() {
        // Constructor should accept negative quantity as per implementation
        Cargo negativeCargo = new Cargo(CargoType.PASSENGERS, -10);
        assertEquals(CargoType.PASSENGERS, negativeCargo.getCargoType());
        assertEquals(-10, negativeCargo.getQuantity());
    }

    @Test
    void testGetCargoType() {
        assertEquals(CargoType.COAL, cargo.getCargoType());
        Cargo passengers = new Cargo(CargoType.PASSENGERS, 50);
        assertEquals(CargoType.PASSENGERS, passengers.getCargoType());
    }

    @Test
    void testGetQuantity() {
        assertEquals(100, cargo.getQuantity());
        Cargo mail = new Cargo(CargoType.MAIL, 200);
        assertEquals(200, mail.getQuantity());
    }

    @Test
    void testSetQuantityPositive() {
        cargo.setQuantity(150);
        assertEquals(150, cargo.getQuantity());
    }

    @Test
    void testSetQuantityZero() {
        cargo.setQuantity(0);
        assertEquals(0, cargo.getQuantity());
    }

    @Test
    void testSetQuantityNegative() {
        // setQuantity should ignore negative values
        cargo.setQuantity(-50);
        assertEquals(100, cargo.getQuantity()); // Quantity should remain unchanged
    }

    @Test
    void testIncreaseQuantityPositive() {
        assertTrue(cargo.increaseQuantity(50));
        assertEquals(150, cargo.getQuantity());
    }

    @Test
    void testIncreaseQuantityZero() {
        assertFalse(cargo.increaseQuantity(0));
        assertEquals(100, cargo.getQuantity()); // Quantity should remain unchanged
    }

    @Test
    void testIncreaseQuantityNegative() {
        assertFalse(cargo.increaseQuantity(-10));
        assertEquals(100, cargo.getQuantity()); // Quantity should remain unchanged
    }

    @Test
    void testDecreaseQuantityPositiveLessThanCurrent() {
        assertTrue(cargo.decreaseQuantity(30));
        assertEquals(70, cargo.getQuantity());
    }

    @Test
    void testDecreaseQuantityPositiveEqualToCurrent() {
        assertTrue(cargo.decreaseQuantity(100));
        assertEquals(0, cargo.getQuantity());
    }

    @Test
    void testDecreaseQuantityPositiveGreaterThanCurrent() {
        assertTrue(cargo.decreaseQuantity(150));
        assertEquals(0, cargo.getQuantity());
    }

    @Test
    void testDecreaseQuantityZero() {
        assertFalse(cargo.decreaseQuantity(0));
        assertEquals(100, cargo.getQuantity()); // Quantity should remain unchanged
    }

    @Test
    void testDecreaseQuantityNegative() {
        assertFalse(cargo.decreaseQuantity(-10));
        assertEquals(100, cargo.getQuantity()); // Quantity should remain unchanged
    }

    @Test
    void testToString() {
        String expected = "(100) Coal";
        assertEquals(expected, cargo.toString());
        Cargo passengers = new Cargo(CargoType.PASSENGERS, 50);
        assertEquals("(50) Passengers", passengers.toString());
    }

    @Test
    void testSerialization() throws Exception {
        Cargo original = new Cargo(CargoType.STEEL, 200);
        ByteArrayOutputStream bos = new ByteArrayOutputStream();
        ObjectOutputStream oos = new ObjectOutputStream(bos);
        oos.writeObject(original);
        oos.flush();
        oos.close();

        ByteArrayInputStream bis = new ByteArrayInputStream(bos.toByteArray());
        ObjectInputStream ois = new ObjectInputStream(bis);
        Cargo deserialized = (Cargo) ois.readObject();

        assertEquals(original.getCargoType(), deserialized.getCargoType());
        assertEquals(original.getQuantity(), deserialized.getQuantity());
    }

    @Test
    void testMultipleCargoTypes() {
        // Test multiple cargo types to ensure consistency
        Cargo[] cargos = {
                new Cargo(CargoType.COAL, 100),
                new Cargo(CargoType.PASSENGERS, 200),
                new Cargo(CargoType.MAIL, 50),
                new Cargo(CargoType.STEEL, 300)
        };

        CargoType[] expectedTypes = {CargoType.COAL, CargoType.PASSENGERS, CargoType.MAIL, CargoType.STEEL};
        int[] expectedQuantities = {100, 200, 50, 300};

        for (int i = 0; i < cargos.length; i++) {
            assertEquals(expectedTypes[i], cargos[i].getCargoType());
            assertEquals(expectedQuantities[i], cargos[i].getQuantity());
        }
    }
}