package pt.ipp.isep.dei.Sprint3.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pt.ipp.isep.dei.Sprint3.domain.constants.StationTypeEnum;
import pt.ipp.isep.dei.Sprint3.domain.constants.StationCenterEnum;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class RouteTest {
    private Station station1;
    private Station station2;
    private Station station3;
    private List<Station> stations;
    private Route route;
    private Route.StationList stationList;

    @BeforeEach
    void setUp() {
        station1 = new Station("Station1", 0, 0, StationTypeEnum.STATION, StationCenterEnum.NE);
        station2 = new Station("Station2", 1, 1, StationTypeEnum.STATION, StationCenterEnum.SE);
        station3 = new Station("Station3", 2, 2, StationTypeEnum.STATION, StationCenterEnum.SW);
        stations = Arrays.asList(station1, station2, station3);
        route = new Route(1, stations);
        stationList = new Route.StationList(stations);
    }

    @Test
    void testRouteConstructorInvalidRouteNumber() {
        assertThrows(IllegalArgumentException.class, () -> new Route(0, stations), "Route number must be greater than 0");
        assertThrows(IllegalArgumentException.class, () -> new Route(-1, stations), "Route number must be greater than 0");
    }

    @Test
    void testRouteConstructorNullStations() {
        assertThrows(NullPointerException.class, () -> new Route(1, null), "Station list cannot be null");
    }

    @Test
    void testRouteConstructorNullStationInList() {
        List<Station> invalidStations = new ArrayList<>(Arrays.asList(station1, null, station3));
        assertThrows(NullPointerException.class, () -> new Route(1, invalidStations), "Station cannot be null");
    }

    @Test
    void testRouteGetNextStation() {
        assertEquals(station2, route.getNextStation(station1));
        assertEquals(station3, route.getNextStation(station2));
        assertEquals(station1, route.getNextStation(station3)); // Loops back
        assertEquals(station1, route.getNextStation(null)); // Null returns first
        assertEquals(station1, route.getNextStation(new Station("Unknown", 4, 4, StationTypeEnum.STATION, StationCenterEnum.NE))); // Unknown returns first
    }

    @Test
    void testStationListDefaultConstructor() {
        Route.StationList emptyList = new Route.StationList();
        assertNotNull(emptyList.getStations());
        assertTrue(emptyList.getStations().isEmpty());
    }
}