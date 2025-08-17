package pt.ipp.isep.dei.Sprint3.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pt.ipp.isep.dei.Sprint3.domain.constants.LineTypeEnum;
import pt.ipp.isep.dei.Sprint3.domain.constants.StationTypeEnum;

import static org.junit.jupiter.api.Assertions.*;

public class RailwayLineMatrixTest {
    private RailwayLineMatrix matrix;
    private Station station1;
    private Station station2;
    private RailwayLine line;

    @BeforeEach
    void setUp() {
        matrix = new RailwayLineMatrix(5, 5);
        station1 = new Station("Station1", 1, 1, StationTypeEnum.DEPOT, null);
        station2 = new Station("Station2", 2, 2, StationTypeEnum.TERMINAL, null);
        line = new RailwayLine(station1, station2, LineTypeEnum.SINGLE, true, 10);
    }

    @Test
    void testConstructorInvalidDimensions() {
        assertThrows(IllegalArgumentException.class, () -> new RailwayLineMatrix(0, 5));
        assertThrows(IllegalArgumentException.class, () -> new RailwayLineMatrix(5, -1));
    }

    @Test
    void testAddValidPosition() {
        assertTrue(matrix.add(1, 1, line));
        assertEquals(line, matrix.get(1, 1));
    }

    @Test
    void testRemoveValidPosition() {
        matrix.add(1, 1, line);
        assertTrue(matrix.remove(1, 1));
        assertNull(matrix.get(1, 1));
    }
}