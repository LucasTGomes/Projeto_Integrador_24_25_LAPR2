package pt.ipp.isep.dei.Sprint3.repositories;

import org.junit.jupiter.api.Test;
import pt.ipp.isep.dei.Sprint3.domain.Organization;
import pt.ipp.isep.dei.Sprint3.domain.User;
import pt.ipp.isep.dei.Sprint3.repository.OrganizationRepository;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class OrganizationRepositoryTest {
    @Test
    void testAddOrganization() {
        OrganizationRepository organizationRepository = new OrganizationRepository();
        Organization organization = new Organization();

        Optional<Organization> returnOrganization = organizationRepository.add(organization);

        assertEquals(organization, returnOrganization.get());
    }

    @Test
    void ensureGetOrganizationByUserWorks() {
        OrganizationRepository organizationRepository = new OrganizationRepository();
        Organization organization = new Organization();
        User user = new User("user@this.company.com");
        organization.addUser(user);
        organizationRepository.add(organization);

        Optional<Organization> result = organizationRepository.getOrganizationByUser(user);

        assertEquals(organization, result.get());
    }

    @Test
    void ensureGetOrganizationByUserFails() {
        OrganizationRepository organizationRepository = new OrganizationRepository();
        Organization organization = new Organization();
        User user = new User("john.doe@this.company.com");
        organization.addUser(user);
        organizationRepository.add(organization);

        User user2 = new User("jane.doe@this.company.com");
        Optional<Organization> result = organizationRepository.getOrganizationByUser(user2);

        assertTrue(result.isEmpty());
    }

    @Test
    void ensureGetOrganizationByEmailWorks() {
        OrganizationRepository organizationRepository = new OrganizationRepository();
        Organization organization = new Organization();
        User user = new User("john.doe@this.company.com");
        organization.addUser(user);
        organizationRepository.add(organization);

        Optional<Organization> result =
                organizationRepository.getOrganizationByUserEmail("john.doe@this.company.com");

        assertEquals(organization, result.get());
    }

    @Test
    void ensureAddOrganizationWorks() {
        OrganizationRepository organizationRepository = new OrganizationRepository();
        Organization organization = new Organization();
        User user = new User("john.doe@this.company.com");
        organization.addUser(user);

        organizationRepository.add(organization);

        Optional<Organization> returnOrganization =
                organizationRepository.getOrganizationByUserEmail("john.doe@this" + ".company.com");

        //Assert
        //Make sure both represents the same object
        assertEquals(organization, returnOrganization.get());
        //Make sure it is a clone (different memory addresses)
        assertNotSame(organization, returnOrganization.get());
    }

    @Test
    void ensureAddOrganizationDuplicateFails() {
        OrganizationRepository organizationRepository = new OrganizationRepository();
        Organization organization = new Organization();
        User user = new User("john.doe@this.company.com");
        organization.addUser(user);
        organizationRepository.add(organization);

        Optional<Organization> result = organizationRepository.add(organization);

        assertTrue(result.isEmpty());
    }
}
