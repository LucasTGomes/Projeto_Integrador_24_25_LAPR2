package pt.ipp.isep.dei.Sprint3.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.lang.reflect.Field;

import static org.junit.jupiter.api.Assertions.*;

public class ElementTest {

    private static class TestElement extends Element {
        public TestElement() {
            super();
        }

        public TestElement(int x, int y) {
            super(x, y);
        }
    }

    @BeforeEach
    void resetIdCounter() throws Exception {
        var field = Element.class.getDeclaredField("idCounter");
        field.setAccessible(true);
        field.set(null, 0);
    }

    @Test
    void testDefaultConstructorAssignsId() {
        TestElement element = new TestElement();
        assertEquals(0, element.getId());
        assertEquals(0, element.getX());
        assertEquals(0, element.getY());
    }

    @Test
    void testParameterizedConstructorAssignsCoordinatesAndId() {
        TestElement element = new TestElement(5, 10);
        assertEquals(5, element.getX());
        assertEquals(10, element.getY());
        assertEquals(0, element.getId());
    }

    @Test
    void testIdAutoIncrement() {
        TestElement e1 = new TestElement();
        TestElement e2 = new TestElement();
        assertEquals(0, e1.getId());
        assertEquals(1, e2.getId());
    }

    @Test
    void testSetAndGetX() {
        TestElement element = new TestElement();
        element.setX(7);
        assertEquals(7, element.getX());
    }

    @Test
    void testSetAndGetY() {
        TestElement element = new TestElement();
        element.setY(3);
        assertEquals(3, element.getY());
    }

    @Test
    void testSetXNegative() {
        TestElement element = new TestElement();
        element.setX(-5);
        assertEquals(-5, element.getX());
        assertEquals(0, element.getY()); // Y should remain unchanged
    }

    @Test
    void testSetYNegative() {
        TestElement element = new TestElement();
        element.setY(-10);
        assertEquals(-10, element.getY());
        assertEquals(0, element.getX()); // X should remain unchanged
    }

    @Test
    void testCreateNewCargoList() {
        TestElement element = new TestElement();
        CargoList cargoList = element.createNewCargoList();
        assertNotNull(cargoList);
        assertTrue(cargoList.isEmpty());
        assertEquals(0, cargoList.size());
    }

    @Test
    void testSerialization() throws Exception {
        TestElement original = new TestElement(5, 10);
        ByteArrayOutputStream bos = new ByteArrayOutputStream();
        ObjectOutputStream oos = new ObjectOutputStream(bos);
        oos.writeObject(original);
        oos.flush();
        oos.close();

        ByteArrayInputStream bis = new ByteArrayInputStream(bos.toByteArray());
        ObjectInputStream ois = new ObjectInputStream(bis);
        TestElement deserialized = (TestElement) ois.readObject();

        assertEquals(original.getId(), deserialized.getId());
        assertEquals(original.getX(), deserialized.getX());
        assertEquals(original.getY(), deserialized.getY());
    }
}