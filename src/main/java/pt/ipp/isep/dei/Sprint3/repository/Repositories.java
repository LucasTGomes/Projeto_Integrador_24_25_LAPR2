package pt.ipp.isep.dei.Sprint3.repository;

import pt.ipp.isep.dei.Sprint3.domain.*;
import pt.ipp.isep.dei.Sprint3.domain.constants.*;

import java.util.ArrayList;
import java.util.List;

/**
 * Inspired on https://refactoring.guru/design-patterns/singleton/java/example
 *
 * The Repositories class works as a Singleton. It defines the getInstance method that serves as an alternative
 * to the constructor and lets client classes access the same instance of this class over and over.
 */
public class Repositories {
    /**
     * The single instance of this class, following the Singleton pattern.
     * Volatile modifier ensures visibility of changes across threads.
     */
    private static Repositories instance;

    /**
     * The repository instance for managing Map objects.
     * Initialized during Singleton construction and remains constant.
     */
    private final MapRepository mapRepository;

    /**
     * Repository responsible for authentication-related operations.
     */
    private final AuthenticationRepository authenticationRepository;

    /**
     * Repository responsible for managing organizations.
     */
    private final OrganizationRepository organizationRepository;



    /**
     * The Singleton's constructor should always be private to prevent direct construction calls with the new operator.
     */
    private Repositories() {
        mapRepository = new MapRepository();
        authenticationRepository = new AuthenticationRepository();
        organizationRepository = new OrganizationRepository();
    }


    /**
     * This is the static method that controls the access to the singleton instance.
     * On the first run, it creates a singleton object and places it into the static attribute.
     * On subsequent runs, it returns the existing object stored in the static attribute.
     */
    public static Repositories getInstance() {
        if (instance == null) {
            synchronized (Repositories.class) {
                instance = new Repositories();
            }
        }
        return instance;
    }

    /**
     * Returns the singleton instance of the MapRepository.
     *
     * @return The map repository instance.
     */
    public MapRepository getMapRepository() {
        return mapRepository;
    }

    /**
     * Returns the singleton instance of the AuthenticationRepository.
     *
     * @return The authentication repository instance.
     */
    public AuthenticationRepository getAuthenticationRepository() {
        return authenticationRepository;
    }

    /**
     * Returns the singleton instance of the OrganizationRepository.
     *
     * @return The organization repository instance.
     */
    public OrganizationRepository getOrganizationRepository() {
        return organizationRepository;
    }
}