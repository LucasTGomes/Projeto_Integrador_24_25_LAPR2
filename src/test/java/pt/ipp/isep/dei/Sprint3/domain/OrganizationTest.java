package pt.ipp.isep.dei.Sprint3.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class OrganizationTest {
    @Test
    void testEqualsSameObject() {
        Organization organization = new Organization();
        assertEquals(organization, organization);
    }

    @Test
    void testEqualsDifferentClass() {
        Organization organization = new Organization();
        assertNotEquals("", organization);
    }

    @Test
    void testEqualsNull() {
        Organization organization = new Organization();
        assertNotEquals(null, organization);
    }

    @Test
    void testEqualsDifferentObject() {
        Organization organization = new Organization();
        Organization organization1 = new Organization();
        assertEquals(organization, organization1);
    }

    @Test
    void testHashCodeSameObject() {
        Organization organization = new Organization();
        assertEquals(organization.hashCode(), organization.hashCode());
    }

    @Test
    void testHashCodeDifferentObject() {
        Organization organization = new Organization();
        Organization organization1 = new Organization();
        assertEquals(organization.hashCode(), organization1.hashCode());
    }

    @Test
        //same hashcode
    void testHashCodeSameObjectSameVATNumber() {
        Organization organization = new Organization();
        Organization organization1 = new Organization();
        assertEquals(organization.hashCode(), organization1.hashCode());
    }

    @Test
    void ensureEqualsFailsWhenComparingNull() {
        Organization organization = new Organization();
        assertNotEquals(organization, null);
    }

    @Test
    void ensureEqualsSuccessWhenComparingSameObject() {
        Organization organization = new Organization();
        assertEquals(organization, organization);
    }


    @Test
    void ensurePlaysFails() {
        Organization organization = new Organization();
        User user = new User("john.doe@this.company.com");

        assertFalse(organization.plays(user));

    }

    @Test
    void ensurePlaysSuccess() {
        Organization organization = new Organization();
        User user = new User("john.doe@this.company.com");
        organization.addUser(user);
        assertTrue(organization.plays(user));
    }

    @Test
    void ensureAnyUserHasEmailFails() {
        Organization organization = new Organization();
        User user = new User("john.doe@this.company.com");
        organization.addUser(user);
        assertFalse(organization.anyUserHasEmail("jane.doe@this.company.com"));
    }

    @Test
    void ensureAnyUserHasEmailWorks() {
        Organization organization = new Organization();
        User user = new User("john.doe@this.company.com");
        organization.addUser(user);
        assertTrue(organization.anyUserHasEmail("john.doe@this.company.com"));
    }

    @Test
    void ensureAddDuplicateUserFails() {
        Organization organization = new Organization();
        User user = new User("john.doe@this.company.com");
        assertTrue(organization.addUser(user));
        assertFalse(organization.addUser(user));
    }

    @Test
    void ensureAddUserWorks() {
        Organization organization = new Organization();
        User user = new User("john.doe@this.company.com");
        assertTrue(organization.addUser(user));
    }

    @Test
    void ensureCloneWorks() {
        Organization organization = new Organization();
        User user = new User("john.doe@this.company.com");
        organization.addUser(user);

        Organization clone = organization.clone();
        assertEquals(organization, clone);
    }
}
