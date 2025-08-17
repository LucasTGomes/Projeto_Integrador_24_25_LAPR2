package pt.ipp.isep.dei.Sprint3.repository;

import pt.ipp.isep.dei.Sprint3.domain.User;
import pt.ipp.isep.dei.Sprint3.domain.Organization;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Repository class responsible for managing a collection of Organization entities.
 */
public class OrganizationRepository {
    private final List<Organization> organizations;

    /**
     * Constructs an empty OrganizationRepository.
     */
    public OrganizationRepository() {
        organizations = new ArrayList<>();
    }

    /**
     * Retrieves an organization in which the specified user participates.
     *
     * @param user The user to search for within organizations.
     * @return An Optional containing the Organization if found; otherwise, an empty Optional.
     */
    public Optional<Organization> getOrganizationByUser(User user) {
        Optional<Organization> returnOrganization = Optional.empty();

        for (Organization organization : organizations) {
            if (organization.plays(user)) {
                returnOrganization = Optional.of(organization);
            }
        }

        return returnOrganization;
    }

    /**
     * Retrieves an organization that contains a user with the specified email.
     *
     * @param email The email to search for within users of organizations.
     * @return An Optional containing the Organization if found; otherwise, an empty Optional.
     */
    public Optional<Organization> getOrganizationByUserEmail(String email) {
        Optional<Organization> returnOrganization = Optional.empty();

        for (Organization organization : organizations) {
            if (organization.anyUserHasEmail(email)) {
                returnOrganization = Optional.of(organization);
            }
        }

        return returnOrganization;
    }

    /**
     * Adds a new organization to the repository if it does not already exist. A clone of the organization is stored internally.
     *
     * @param organization The organization to add.
     * @return An Optional containing the added organization clone if successful; otherwise, an empty Optional.
     */
    public Optional<Organization> add(Organization organization) {
        Optional<Organization> newOrganization = Optional.empty();
        boolean operationSuccess = false;

        if (validateOrganization(organization)) {
            newOrganization = Optional.of(organization.clone());
            operationSuccess = organizations.add(newOrganization.get());
        }

        if (!operationSuccess) {
            newOrganization = Optional.empty();
        }

        return newOrganization;

    }

    /**
     * Validates whether the given organization already exists in the repository.
     *
     * @param organization The organization to validate.
     * @return True if the organization does not exist in the repository; false otherwise.
     */
    private boolean validateOrganization(Organization organization) {
        return !organizations.contains(organization);
    }
}