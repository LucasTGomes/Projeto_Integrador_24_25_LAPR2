package pt.ipp.isep.dei.Sprint3.ui.console.authorization;

import pt.ipp.isep.dei.Sprint3.controller.AuthenticationController;
import pt.ipp.isep.dei.Sprint3.ui.console.menu.EditorUI;
import pt.ipp.isep.dei.Sprint3.ui.console.menu.GameContextUI;
import pt.ipp.isep.dei.Sprint3.ui.console.menu.MenuItem;
import pt.ipp.isep.dei.Sprint3.ui.console.utils.Utils;
import pt.isep.lei.esoft.auth.mappers.dto.UserRoleDTO;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;


/**
 * User Interface class for managing user authentication in console.
 * <p>
 * It handles user login, role selection, role-based redirection, and logout.
 */
public class AuthenticationUI implements Runnable {
    private final AuthenticationController ctrl;

    /**
     * Constructs the Authentication UI and initializes the controller.
     */
    public AuthenticationUI() {
        ctrl = new AuthenticationController();
    }

    /**
     * Executes the authentication flow: login, role selection, role UI redirection, and logout.
     */
    @Override
    public void run() {
        boolean success = doLogin();

        if (success) {
            List<UserRoleDTO> roles = this.ctrl.getUserRoles();
            if ((roles == null) || (roles.isEmpty())) {
                System.out.println("No role assigned to user.");
            } else {
                UserRoleDTO role = selectsRole(roles);
                if (!Objects.isNull(role)) {
                    List<MenuItem> rolesUI = getMenuItemForRoles();
                    this.redirectToRoleUI(rolesUI, role);
                } else {
                    System.out.println("No role selected.");
                }
            }
        }
        this.logout();
    }

    /**
     * Returns the list of available menu items corresponding to user roles.
     *
     * @return List of {@link MenuItem} for each role supported.
     */
    private List<MenuItem> getMenuItemForRoles() {
        List<MenuItem> rolesUI = new ArrayList<>();
        rolesUI.add(new MenuItem(AuthenticationController.ROLE_PLAYER, new GameContextUI()));
        rolesUI.add(new MenuItem(AuthenticationController.ROLE_EDITOR, new EditorUI()));

        return rolesUI;
    }

    /**
     * Handles the user login process via console input. Allows up to 3 attempts for the user to input valid credentials.
     *
     * @return true if login is successful; false otherwise.
     */
    private boolean doLogin() {
        System.out.println("\n\n--- LOGIN UI ---------------------------");

        int maxAttempts = 3;
        boolean success = false;
        do {
            maxAttempts--;
            String id = Utils.readLineFromConsole("Enter UserId/Email: ");
            String pwd = Utils.readLineFromConsole("Enter Password: ");

            success = ctrl.doLogin(id, pwd);
            if (!success) {
                System.out.println("Invalid UserId and/or Password. \n You have  " + maxAttempts + " more attempt(s).");
            }

        } while (!success && maxAttempts > 0);
        return success;
    }

    /**
     * Performs user logout by calling the controller.
     */
    private void logout() {
        ctrl.doLogout();
    }

    /**
     * Redirects the user to the UI associated with the selected role. If no UI is found for the role, a message is displayed.
     *
     * @param rolesUI List of menu items representing role UIs.
     * @param role    The role selected by the user.
     */
    private void redirectToRoleUI(List<MenuItem> rolesUI, UserRoleDTO role) {
        boolean found = false;
        Iterator<MenuItem> it = rolesUI.iterator();
        while (it.hasNext() && !found) {
            MenuItem item = it.next();
            found = item.hasDescription(role.getDescription());
            if (found) {
                item.run();
            }
        }
        if (!found) {
            System.out.println("There is no UI for users with role '" + role.getDescription() + "'");
        }
    }

    /**
     * Allows the user to select one role from the list of roles. If there is only one role, it is returned automatically.
     *
     * @param roles List of available {@link UserRoleDTO}.
     * @return The selected {@link UserRoleDTO} or null if no selection is made.
     */
    private UserRoleDTO selectsRole(List<UserRoleDTO> roles) {
        if (roles.size() == 1) {
            return roles.get(0);
        } else {
            return (UserRoleDTO) Utils.showAndSelectOne(roles, "Select the role you want to adopt in this session:");
        }
    }
}