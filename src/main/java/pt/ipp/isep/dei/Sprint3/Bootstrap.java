package pt.ipp.isep.dei.Sprint3;

import pt.ipp.isep.dei.Sprint3.controller.AuthenticationController;
import pt.ipp.isep.dei.Sprint3.domain.Organization;
import pt.ipp.isep.dei.Sprint3.domain.User;
import pt.ipp.isep.dei.Sprint3.repository.AuthenticationRepository;
import pt.ipp.isep.dei.Sprint3.repository.OrganizationRepository;
import pt.ipp.isep.dei.Sprint3.repository.Repositories;

/**
 * Class responsible for bootstrapping initial data into the system.
 * This includes adding initial organizations and users into their respective repositories.
 */
public class Bootstrap implements Runnable {

    /**
     * Executes the bootstrap process by adding organizations and users.
     */
    @Override
    public void run() {
        addOrganization();
        addUsers();
    }

    /**
     * Adds sample organizations to the OrganizationRepository as part of the bootstrap.
     * <p>
     * Creates an organization and adds sample users before saving it.
     */
    private void addOrganization() {
        // Get organization repository
        OrganizationRepository organizationRepository = Repositories.getInstance().getOrganizationRepository();

        Organization organization = new Organization();
        organization.addUser(new User("player@this.app"));
        organization.addUser(new User("editor@this.app"));
        organizationRepository.add(organization);
    }

    /**
     * Adds sample users and their roles to the AuthenticationRepository as part of the bootstrap.
     * <p>
     * Defines roles and creates users assigned to these roles.
     */
    private void addUsers() {
        // Get authentication repository
        AuthenticationRepository authenticationRepository = Repositories.getInstance().getAuthenticationRepository();

        authenticationRepository.addUserRole(AuthenticationController.ROLE_EDITOR, AuthenticationController.ROLE_EDITOR);
        authenticationRepository.addUserRole(AuthenticationController.ROLE_PLAYER, AuthenticationController.ROLE_PLAYER);

        authenticationRepository.addUserWithRole("Editor", "editor@isep.project", "editor", AuthenticationController.ROLE_EDITOR);
        authenticationRepository.addUserWithRole("Player", "player@isep.project", "player", AuthenticationController.ROLE_PLAYER);
    }
}