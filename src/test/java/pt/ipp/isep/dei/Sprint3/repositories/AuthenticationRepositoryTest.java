package pt.ipp.isep.dei.Sprint3.repositories;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pt.ipp.isep.dei.Sprint3.repository.AuthenticationRepository;
import pt.isep.lei.esoft.auth.UserSession;

import static org.junit.jupiter.api.Assertions.*;

public class AuthenticationRepositoryTest {

    private AuthenticationRepository authenticationRepository;

    @BeforeEach
    public void setUp() {
        authenticationRepository = new AuthenticationRepository();
    }

    @Test
    public void testAddUserRole() {
        boolean result = authenticationRepository.addUserRole("testRole", "Test Role");
        assertTrue(result, "A valid role should be added successfully.");
    }

    @Test
    public void testAddUserWithRole() {
        authenticationRepository.addUserRole("testRole", "Test Role");
        boolean result = authenticationRepository.addUserWithRole("Test User", "test@example.com", "secure123", "testRole");
        assertTrue(result, "A user with a valid role should be added successfully.");
    }

    @Test
    public void testDoLoginSuccess() {
        authenticationRepository.addUserRole("loginRole", "Login Role");
        authenticationRepository.addUserWithRole("Alice", "alice@example.com", "alicePass", "loginRole");

        boolean result = authenticationRepository.doLogin("alice@example.com", "alicePass");
        assertTrue(result, "Login should succeed with valid credentials.");
    }

    @Test
    public void testDoLoginFailure() {
        boolean result = authenticationRepository.doLogin("nonexistent@example.com", "invalid");
        assertFalse(result, "Login should fail with invalid credentials.");
    }

    @Test
    public void testDoLogout() {
        authenticationRepository.addUserRole("logoutRole", "Logout Role");
        authenticationRepository.addUserWithRole("Bob", "bob@example.com", "bobPass", "logoutRole");
        authenticationRepository.doLogin("bob@example.com", "bobPass");

        authenticationRepository.doLogout();
        UserSession session = authenticationRepository.getCurrentUserSession();

        assertFalse(session.isLoggedIn(), "User should be logged out after calling doLogout.");
    }

    @Test
    public void testGetCurrentUserSession() {
        authenticationRepository.addUserRole("sessionRole", "Session Role");
        authenticationRepository.addUserWithRole("Carlos", "carlos@example.com", "carlosPwd", "sessionRole");
        authenticationRepository.doLogin("carlos@example.com", "carlosPwd");

        UserSession session = authenticationRepository.getCurrentUserSession();
        assertNotNull(session, "User session should not be null after login.");
        assertTrue(session.isLoggedIn(), "User should be logged in.");
    }
}
