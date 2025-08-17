package pt.ipp.isep.dei.Sprint3.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pt.ipp.isep.dei.Sprint3.domain.constants.CargoType;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class PortTest {
    private Port port;
    private Scenario scenario;
    private CargoList imports;
    private List<CargoType> exports;
    private CargoList supply;
    private List<CargoType> demand;

    @BeforeEach
    void setUp() {
        imports = new CargoList();
        imports.add(new Cargo(CargoType.PASSENGERS, 10));
        exports = Arrays.asList(CargoType.COAL);
        supply = new CargoList();
        supply.add(new Cargo(CargoType.AUTOS, 5));
        demand = Arrays.asList(CargoType.PASSENGERS);
        PortBehavior portBehavior = new PortBehavior(imports, exports, supply, demand);
        scenario = new Scenario("TestMap");
        scenario.setPortBehavior(imports, exports, supply, demand);
        port = new Port(5, 5);
        port = new Port(port, scenario); // Use copy constructor to set behavior
    }

    @Test
    void testConstructor() {
        Port basicPort = new Port(5, 5);
        assertEquals(5, basicPort.getX());
        assertEquals(5, basicPort.getY());
    }

    @Test
    void testCopyConstructor() {
        Port copyPort = new Port(port, scenario);
        assertEquals(port.getX(), copyPort.getX());
        assertEquals(port.getY(), copyPort.getY());
        assertEquals(port.getImports().toList(), copyPort.getImports().toList());
        assertEquals(port.getExports(), copyPort.getExports());
        assertEquals(port.getSupply().toList(), copyPort.getSupply().toList());
        assertEquals(port.getDemand(), copyPort.getDemand());
    }

    @Test
    void testGetImports() {
        CargoList portImports = port.getImports();
        assertEquals(1, portImports.toList().size());
        assertEquals(CargoType.PASSENGERS, portImports.toList().get(0).getCargoType());
        assertEquals(10, portImports.toList().get(0).getQuantity());
    }

    @Test
    void testGetExports() {
        List<CargoType> portExports = port.getExports();
        assertEquals(1, portExports.size());
        assertEquals(CargoType.COAL, portExports.get(0));
    }

    @Test
    void testGetSupply() {
        CargoList portSupply = port.getSupply();
        assertEquals(1, portSupply.toList().size());
        assertEquals(CargoType.AUTOS, portSupply.toList().get(0).getCargoType());
        assertEquals(5, portSupply.toList().get(0).getQuantity());
    }

    @Test
    void testGetDemand() {
        List<CargoType> portDemand = port.getDemand();
        assertEquals(1, portDemand.size());
        assertEquals(CargoType.PASSENGERS, portDemand.get(0));
    }

    @Test
    void testChangeImports() {
        CargoList scenarioAffectedCargo = new CargoList();
        scenarioAffectedCargo.add(new Cargo(CargoType.PASSENGERS, 20));
        port.changeImports(scenarioAffectedCargo);
        assertEquals(20, port.getImports().toList().get(0).getQuantity());
    }

    @Test
    void testChangeSupply() {
        CargoList scenarioAffectedCargo = new CargoList();
        scenarioAffectedCargo.add(new Cargo(CargoType.AUTOS, 15));
        port.changeSupply(scenarioAffectedCargo);
        assertEquals(15, port.getSupply().toList().get(0).getQuantity());
    }

    @Test
    void testGenerateImports() {
        port.generateImports();
        CargoList cargo = port.getCargo();
        assertEquals(1, cargo.toList().size());
        assertEquals(CargoType.PASSENGERS, cargo.toList().get(0).getCargoType());
        assertEquals(10, cargo.toList().get(0).getQuantity());
    }

    @Test
    void testReceiveDemandValid() {
        assertTrue(port.receiveDemand(new Cargo(CargoType.PASSENGERS, 10)));
    }

    @Test
    void testReceiveDemandInvalid() {
        assertFalse(port.receiveDemand(new Cargo(CargoType.COAL, 10)));
        assertFalse(port.receiveDemand(new Cargo(CargoType.PASSENGERS, 0)));
    }
}