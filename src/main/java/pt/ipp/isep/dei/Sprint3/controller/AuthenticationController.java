package pt.ipp.isep.dei.Sprint3.controller;

import pt.ipp.isep.dei.Sprint3.repository.AuthenticationRepository;
import pt.ipp.isep.dei.Sprint3.repository.Repositories;
import pt.isep.lei.esoft.auth.mappers.dto.UserRoleDTO;

import java.util.List;

/**
 * This class serves as the controller for handling user authentication processes, including login, logout, and retrieval of user roles.
 */
public class AuthenticationController {

    /**
     * Constant representing the "EDITOR" user role.
     */
    public static final String ROLE_EDITOR = "EDITOR";

    /**
     * Constant representing the "PLAYER" user role.
     */
    public static final String ROLE_PLAYER = "PLAYER";

    /**
     * Constructs an AuthenticationController and initializes the AuthenticationRepository from the central repository manager.
     */
    private final AuthenticationRepository authenticationRepository;

    public AuthenticationController() {
        this.authenticationRepository = Repositories.getInstance().getAuthenticationRepository();
    }

    /**
     * Attempts to authenticate a user with the given email and password.
     *
     * @param email The email address of the user.
     * @param pwd   The password of the user.
     * @return True if login is successful; false otherwise.
     */
    public boolean doLogin(String email, String pwd) {
        try {
            return authenticationRepository.doLogin(email, pwd);
        } catch (IllegalArgumentException ex) {
            return false;
        }
    }

    /**
     * Retrieves the list of roles associated with the currently logged-in user.
     *
     * @return A list of {@link UserRoleDTO} representing the user's roles,
     * or null if no user is logged in.
     */
    public List<UserRoleDTO> getUserRoles() {
        if (authenticationRepository.getCurrentUserSession().isLoggedIn()) {
            return authenticationRepository.getCurrentUserSession().getUserRoles();
        }
        return null;
    }

    /**
     * Logs out the currently authenticated user.
     */
    public void doLogout() {
        authenticationRepository.doLogout();
    }
}