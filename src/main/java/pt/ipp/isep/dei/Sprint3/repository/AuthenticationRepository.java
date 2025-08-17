package pt.ipp.isep.dei.Sprint3.repository;

import pt.isep.lei.esoft.auth.AuthFacade;
import pt.isep.lei.esoft.auth.UserSession;

/**
 * Repository class responsible for handling authentication operations by delegating calls to the underlying AuthFacade.
 */
public class AuthenticationRepository {
    private final AuthFacade authenticationFacade;

    /**
     * Constructs an AuthenticationRepository instance initializing the internal authentication facade.
     */
    public AuthenticationRepository() {
        authenticationFacade = new AuthFacade();
    }

    /**
     * Attempts to log in a user with the provided email and password.
     *
     * @param email The email of the user trying to log in.
     * @param pwd The password of the user.
     * @return True if the login was successful and the user is logged in; false otherwise.
     */
    public boolean doLogin(String email, String pwd) {
        return authenticationFacade.doLogin(email, pwd).isLoggedIn();
    }

    /**
     * Logs out the current user session.
     */
    public void doLogout() {
        authenticationFacade.doLogout();
    }

    /**
     * Retrieves the current user session.
     *
     * @return The UserSession object representing the current logged-in session.
     */
    public UserSession getCurrentUserSession() {
        return authenticationFacade.getCurrentUserSession();
    }

    /**
     * Adds a new user role with the specified identifier and description.
     *
     * @param id The unique identifier for the role.
     * @param description The description of the role.
     * @return True if the role was successfully added; false otherwise.
     */
    public boolean addUserRole(String id, String description) {
        return authenticationFacade.addUserRole(id, description);
    }

    /**
     * Adds a new user with the specified role.
     *
     * @param name The name of the new user.
     * @param email The email of the new user.
     * @param pwd The password for the new user.
     * @param roleId The identifier of the role to assign to the new user.
     * @return True if the user was successfully added with the specified role; false otherwise.
     */
    public boolean addUserWithRole(String name, String email, String pwd, String roleId) {
        return authenticationFacade.addUserWithRole(name, email, pwd, roleId);
    }
}