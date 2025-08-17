package pt.ipp.isep.dei.Sprint3.repositories;

import org.junit.jupiter.api.*;
import pt.ipp.isep.dei.Sprint3.domain.*;
import pt.ipp.isep.dei.Sprint3.repository.MapRepository;
import pt.ipp.isep.dei.Sprint3.repository.Repositories;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class RepositoriesTest {

    private Repositories repositories;

    @BeforeEach
    void setUp() {
        repositories = Repositories.getInstance();
    }

    @Test
    void testSingletonReturnsSameInstance() {
        Repositories otherInstance = Repositories.getInstance();
        assertSame(repositories, otherInstance);
    }
}
