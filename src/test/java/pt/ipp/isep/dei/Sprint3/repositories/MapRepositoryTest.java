package pt.ipp.isep.dei.Sprint3.repositories;

import org.junit.jupiter.api.*;
import pt.ipp.isep.dei.Sprint3.domain.Map;
import pt.ipp.isep.dei.Sprint3.repository.MapRepository;

import java.io.File;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

public class MapRepositoryTest {

    private MapRepository repository;

    @BeforeEach
    public void setUp() {
        repository = new MapRepository();
        cleanMapsDirectory();
    }

    @AfterEach
    public void tearDown() {
        cleanMapsDirectory();
    }

    private void cleanMapsDirectory() {
        File dir = new File("maps");
        if (dir.exists() && dir.isDirectory()) {
            for (File file : dir.listFiles()) {
                if (file.getName().endsWith(".ser")) {
                    file.delete();
                }
            }
        }
    }

    @Test
    public void testCreateMap_Success() {
        Map map = repository.createMap("mapTest1", 10, 10, 1);
        assertNotNull(map);
        assertEquals("mapTest1", map.getName());
        assertTrue(new File("maps/mapTest1.ser").exists());
    }

    @Test
    public void testCreateMap_DuplicateName_ThrowsException() {
        repository.createMap("duplicateMap", 5, 5, 1);
        assertThrows(IllegalArgumentException.class, () ->
                repository.createMap("duplicateMap", 6, 6, 1));
    }

    @Test
    public void testAddMap_Valid() {
        Map map = new Map("addedMap", 20, 20, 2);
        boolean result = repository.addMap(map);
        assertTrue(result);
        assertEquals(1, repository.getMapList().size());
    }

    @Test
    public void testGetMapList() {
        repository.createMap("map1", 10, 10, 1);
        repository.createMap("map2", 15, 15, 2);
        List<Map> maps = repository.getMapList();
        assertEquals(2, maps.size());
    }

    @Test
    public void testGetMapByName_ExistsInMemory() {
        repository.createMap("memMap", 10, 10, 1);
        Optional<Map> optionalMap = repository.getMapByName("memMap");
        assertTrue(optionalMap.isPresent());
        assertEquals("memMap", optionalMap.get().getName());
    }

    @Test
    public void testGetMapByName_LoadFromDisk() {
        repository.createMap("diskMap", 8, 8, 1);
        MapRepository newRepository = new MapRepository(); // new instance, no map in memory
        Optional<Map> loadedMap = newRepository.getMapByName("diskMap");
        assertTrue(loadedMap.isPresent());
        assertEquals("diskMap", loadedMap.get().getName());
    }

    @Test
    public void testGetMapByName_NotFound() {
        Optional<Map> result = repository.getMapByName("nonexistentMap");
        assertFalse(result.isPresent());
    }
}
