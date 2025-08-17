package pt.ipp.isep.dei.Sprint3.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class UserTest {
    @Test
    public void testEqualsSameObject() {
        User user = new User("user@example.com");
        assertEquals(user, user);
    }

    @Test
    public void testEqualsEqualObjects() {
        User user1 = new User("user@example.com");
        User user2 = new User("user@example.com");
        assertEquals(user1, user2);
    }

    @Test
    public void testEqualsDifferentObjects() {
        User user1 = new User("user1@example.com");
        User user2 = new User("user2@example.com");
        assertNotEquals(user1, user2);
    }

    @Test
    public void testEqualsWithNull() {
        User user = new User("user@example.com");
        assertNotEquals(user, null);
    }

    @Test
    public void testEqualsWithDifferentClass() {
        User user = new User("user@example.com");
        String other = "user@example.com";
        assertNotEquals(user, other);
    }

    @Test
    public void testHashCodeSameForEqualUsers() {
        User user1 = new User("user@example.com");
        User user2 = new User("user@example.com");
        assertEquals(user1.hashCode(), user2.hashCode());
    }

    @Test
    public void testHasEmailReturnsTrue() {
        User user = new User("user@example.com");
        assertTrue(user.hasEmail("user@example.com"));
    }

    @Test
    public void testHasEmailReturnsFalse() {
        User user = new User("user@example.com");
        assertFalse(user.hasEmail("other@example.com"));
    }

    @Test
    public void testCloneCreatesEqualUser() {
        User original = new User("user@example.com");
        User cloned = original.clone();

        assertEquals(original, cloned);
        assertNotSame(original, cloned);
    }
}
