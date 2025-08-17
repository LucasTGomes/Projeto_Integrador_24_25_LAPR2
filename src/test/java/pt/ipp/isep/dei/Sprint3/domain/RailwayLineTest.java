package pt.ipp.isep.dei.Sprint3.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pt.ipp.isep.dei.Sprint3.domain.constants.CargoType;
import pt.ipp.isep.dei.Sprint3.domain.constants.LineTypeEnum;
import pt.ipp.isep.dei.Sprint3.domain.constants.StationTypeEnum;
import pt.ipp.isep.dei.Sprint3.domain.constants.StationCenterEnum;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class RailwayLineTest {
    private Station station1;
    private Station station2;
    private Station station3;
    private RailwayLine line;
    private final double scale = 10.0;

    // Stubs for dependencies
    static class Element implements Serializable {
        private final int x;
        private final int y;

        public Element(int x, int y) {
            this.x = x;
            this.y = y;
        }

        public int getX() { return x; }
        public int getY() { return y; }
    }

    static class Building implements Serializable {
        private final BuildingTypeEnum type;

        public Building(BuildingTypeEnum type) {
            this.type = type;
        }

        public BuildingTypeEnum getType() { return type; }
    }

    static class BuildingTypeEnum implements Serializable {
        public static final BuildingTypeEnum Building = new BuildingTypeEnum("Building");
        private final String name;

        public BuildingTypeEnum(String name) { this.name = name; }
        public BuildingTypeEnum getReplacesBuildings() { return null; }
        public double getBonus() { return 0.0; }
    }

    static class CargoList implements Serializable {
        private final List<Cargo> cargos = new ArrayList<>();

        public void add(CargoType type, int frequency) { cargos.add(new Cargo(type, frequency)); }
        public void add(Cargo cargo) { cargos.add(cargo); }
        public List<Cargo> toList() { return new ArrayList<>(cargos); }
        public int cargoSize() { return cargos.size(); }
        public void emptyCargo() { cargos.clear(); }
        public void increase(CargoList other) { cargos.addAll(other.toList()); }
        public CargoList cloneList() { return this; } // Simplified stub
    }

    static class Cargo implements Serializable {
        private final CargoType type;
        private final int frequency;

        public Cargo(CargoType type, int frequency) { this.type = type; this.frequency = frequency; }
        public CargoType getCargoType() { return type; }
        public int getQuantity() { return frequency; }
        public void setQuantity(int quantity) { /* Stub */ }
    }

    @BeforeEach
    void setUp() {
        station1 = new Station("Station1", 0, 0, StationTypeEnum.STATION, StationCenterEnum.NE);
        station2 = new Station("Station2", 3, 4, StationTypeEnum.STATION, StationCenterEnum.SE);
        station3 = new Station("Station3", 1, 1, StationTypeEnum.STATION, StationCenterEnum.SW);
        line = new RailwayLine(station1, station2, LineTypeEnum.SINGLE, true, scale);
    }

    @Test
    void testConstructorWithScaleValid() {
        assertArrayEquals(new Station[]{station1, station2}, line.getStations());
        assertEquals(LineTypeEnum.SINGLE, line.getLineType());
        assertTrue(line.isElectric());
        // Distance = sqrt((3-0)^2 + (4-0)^2) * 10 = sqrt(9 + 16) * 10 = 5 * 10 = 50
        assertEquals(50.0, line.getDistance(), 0.001);
    }

    @Test
    void testConstructorWithScaleNullInputs() {
        assertThrows(NullPointerException.class, () -> new RailwayLine(null, station2, LineTypeEnum.SINGLE, true, scale));
        assertThrows(NullPointerException.class, () -> new RailwayLine(station1, null, LineTypeEnum.SINGLE, true, scale));
        assertThrows(NullPointerException.class, () -> new RailwayLine(station1, station2, null, true, scale));
    }

    @Test
    void testConstructorWithDistanceNullInputs() {
        assertThrows(NullPointerException.class, () -> new RailwayLine(null, station2, LineTypeEnum.DOUBLE, false, 100));
        assertThrows(NullPointerException.class, () -> new RailwayLine(station1, null, LineTypeEnum.DOUBLE, false, 100));
        assertThrows(NullPointerException.class, () -> new RailwayLine(station1, station2, null, false, 100));
    }

    @Test
    void testGetLineType() {
        assertEquals(LineTypeEnum.SINGLE, line.getLineType());
        RailwayLine doubleLine = new RailwayLine(station1, station2, LineTypeEnum.DOUBLE, true, scale);
        assertEquals(LineTypeEnum.DOUBLE, doubleLine.getLineType());
    }

    @Test
    void testIsElectric() {
        assertTrue(line.isElectric());
        RailwayLine nonElectricLine = new RailwayLine(station1, station2, LineTypeEnum.SINGLE, false, scale);
        assertFalse(nonElectricLine.isElectric());
    }

    @Test
    void testEquals() {
        RailwayLine sameLine = new RailwayLine(station1, station2, LineTypeEnum.SINGLE, true, scale);
        RailwayLine reverseLine = new RailwayLine(station2, station1, LineTypeEnum.SINGLE, true, scale);
        RailwayLine differentLine = new RailwayLine(station1, station3, LineTypeEnum.SINGLE, true, scale);

        assertEquals(line, sameLine);
        assertEquals(line, reverseLine); // Order of stations doesn't matter
        assertNotEquals(line, differentLine);
        assertNotEquals(line, null);
        assertNotEquals(line, new Object());
    }

    @Test
    void testCompareTo() {
        // Same line type, electric vs. non-electric
        RailwayLine nonElectricLine = new RailwayLine(station1, station2, LineTypeEnum.SINGLE, false, scale);
        assertTrue(line.compareTo(nonElectricLine) > 0); // Electric > non-electric
        assertTrue(nonElectricLine.compareTo(line) < 0);

        // Same electric status, different line types
        RailwayLine doubleLine = new RailwayLine(station1, station2, LineTypeEnum.DOUBLE, true, scale);
        assertTrue(line.compareTo(doubleLine) < 0); // SINGLE < DOUBLE
        assertTrue(doubleLine.compareTo(line) > 0);

        // Same electric and line type
        RailwayLine sameLine = new RailwayLine(station1, station2, LineTypeEnum.SINGLE, true, scale);
        assertEquals(0, line.compareTo(sameLine));

        // Null comparison
        assertTrue(line.compareTo(null) > 0);
    }
}