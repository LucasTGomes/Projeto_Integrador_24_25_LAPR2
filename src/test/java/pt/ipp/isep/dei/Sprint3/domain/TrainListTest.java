package pt.ipp.isep.dei.Sprint3.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pt.ipp.isep.dei.Sprint3.domain.constants.CargoType;
import pt.ipp.isep.dei.Sprint3.domain.constants.FuelType;
import pt.ipp.isep.dei.Sprint3.domain.constants.LocomotiveEnum;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class TrainListTest {
    private TrainList trainList;
    private Train train1;
    private Train train2;
    private Train train3;

    // Stub for CargoList dependency
    static class CargoList implements Serializable {
        private final List<Cargo> cargos = new ArrayList<>();
        public void add(CargoType type, int frequency) { cargos.add(new Cargo(type, frequency)); }
        public int cargoSize() { return cargos.size(); }
        public List<Cargo> toList() { return new ArrayList<>(cargos); }
        public void emptyCargo() { cargos.clear(); }
        public void increase(CargoList other) { cargos.addAll(other.toList()); }
        @Override
        public String toString() { return cargos.toString(); }
    }

    static class Cargo implements Serializable {
        private final CargoType type;
        private final int frequency;
        public Cargo(CargoType type, int frequency) { this.type = type; this.frequency = frequency; }
        public CargoType getCargoType() { return type; }
        public int getQuantity() { return frequency; }
    }

    @BeforeEach
    void setUp() {
        trainList = new TrainList();
        train1 = new Train(LocomotiveEnum.STEPHENSON_ROCKET, "TrainA");
        train2 = new Train(LocomotiveEnum.STEPHENSON_ROCKET, "TrainB");
        train3 = new Train(LocomotiveEnum.ALCO_PA_1, "TrainC");
    }

    @Test
    void testConstructor() {
        assertNotNull(trainList.toList());
        assertTrue(trainList.toList().isEmpty());
    }

    @Test
    void testGet() {
        trainList.add(train1);
        trainList.add(train2);
        assertEquals(train1, trainList.get(0));
        assertEquals(train2, trainList.get(1));
        assertThrows(IndexOutOfBoundsException.class, () -> trainList.get(2));
        assertThrows(IndexOutOfBoundsException.class, () -> trainList.get(-1));
    }

    @Test
    void testGetGroupedListLocomotive() {
        // Empty list
        assertNull(trainList.getGroupedListLocomotive());

        // Single locomotive type
        trainList.add(train1); // Stephenson Rocket
        assertEquals(LocomotiveEnum.STEPHENSON_ROCKET, trainList.getGroupedListLocomotive());

        // Multiple locomotive types
        trainList.add(train3); // Alco PA-1
        assertNull(trainList.getGroupedListLocomotive());

        // Add another train with same locomotive as train1
        trainList = new TrainList();
        trainList.add(train1);
        trainList.add(train2); // Stephenson Rocket
        assertEquals(LocomotiveEnum.STEPHENSON_ROCKET, trainList.getGroupedListLocomotive());
    }

    @Test
    void testGroupAndSortTrains() {
        trainList.add(train3); // Alco PA-1, TrainC
        trainList.add(train1); // Stephenson Rocket, TrainA
        trainList.add(train2); // Stephenson Rocket, TrainB

        List<TrainList> grouped = trainList.groupAndSortTrains();
        assertEquals(2, grouped.size());

        // Check Stephenson Rocket group (sorted: TrainA, TrainB)
        TrainList rocketGroup = grouped.stream()
                .filter(group -> group.getGroupedListLocomotive() == LocomotiveEnum.STEPHENSON_ROCKET)
                .findFirst()
                .orElse(null);
        assertNotNull(rocketGroup);
        assertEquals(2, rocketGroup.toList().size());
        assertEquals("TrainA", rocketGroup.get(0).getName());
        assertEquals("TrainB", rocketGroup.get(1).getName());

        // Check Alco PA-1 group (TrainC)
        TrainList alcoGroup = grouped.stream()
                .filter(group -> group.getGroupedListLocomotive() == LocomotiveEnum.ALCO_PA_1)
                .findFirst()
                .orElse(null);
        assertNotNull(alcoGroup);
        assertEquals(1, alcoGroup.toList().size());
        assertEquals("TrainC", alcoGroup.get(0).getName());

        // Empty list
        trainList = new TrainList();
        assertTrue(trainList.groupAndSortTrains().isEmpty());
    }

    @Test
    void testSortTrainsByName() {
        trainList.add(train3); // TrainC
        trainList.add(train1); // TrainA
        trainList.add(train2); // TrainB

        trainList.sortTrainsByName();
        assertEquals("TrainA", trainList.get(0).getName());
        assertEquals("TrainB", trainList.get(1).getName());
        assertEquals("TrainC", trainList.get(2).getName());

        // Empty list
        trainList = new TrainList();
        trainList.sortTrainsByName();
        assertTrue(trainList.toList().isEmpty());

        // Single train
        trainList.add(train1);
        trainList.sortTrainsByName();
        assertEquals("TrainA", trainList.get(0).getName());
    }
}