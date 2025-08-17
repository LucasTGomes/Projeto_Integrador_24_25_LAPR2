package pt.ipp.isep.dei.Sprint3.domain;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents an organization composed of a list of users.
 */
public class Organization {
    private final List<User> userList;

    /**
     * This method is the constructor of the organization.
     */
    public Organization() {
        userList = new ArrayList<>();
    }

    /**
     * Checks if the specified user is part of the organization.
     *
     * @param user The user to be checked.
     * @return True if the user is part of the organization; otherwise, false.
     */
    public boolean plays(User user) {
        return userList.contains(user);
    }

    /**
     * Checks whether any user in the organization has the specified email.
     *
     * @param email The email to be verified.
     * @return True if a user with the given email exists in the organization; otherwise, false.
     */
    public boolean anyUserHasEmail(String email) {
        boolean result = false;
        for (User employee : userList) {
            if (employee.hasEmail(email)) {
                result = true;
            }
        }
        return result;
    }

    /**
     * Adds a user to the organization if they are not already present.
     *
     * @param user The user to be added.
     * @return True if the user was successfully added; otherwise, false.
     */
    public boolean addUser(User user) {
        boolean success = false;
        if (validatePlayer(user)) {
            success = userList.add(user);
        }
        return success;
    }

    /**
     * Validates whether the user is not already part of the organization.
     *
     * @param player The user to validate.
     * @return True if the user is not already included; otherwise, false.
     */
    private boolean validatePlayer(User player) {
        return playerListDoNotContain(player);
    }

    /**
     * Helper method to check if the user list does not contain the given player.
     *
     * @param player The user to check.
     * @return True if the user is not contained in the user list; otherwise, false.
     */
    private boolean playerListDoNotContain(User player) {
        return !userList.contains(player);
    }

    /**
     * Creates a deep copy (clone) of the current organization, including cloned instances of its users.
     *
     * @return A new Organization object identical to the current one.
     */
    public Organization clone() {
        Organization clone = new Organization();

        for (User in : this.userList) {
            clone.userList.add(in.clone());
        }

        return clone;
    }

    /**
     * Determines whether this organization is equal to another object.
     * Two organizations are considered equal if they contain the same users.
     *
     * @param obj The object to compare with.
     * @return True if the organizations are equal; otherwise, false.
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        Organization that = (Organization) obj;

        return this.userList.containsAll(that.userList) &&
                that.userList.containsAll(this.userList);
    }

    /**
     * Generates a hash code based on the user list of the organization.
     *
     * @return The hash code value for this object.
     */
    @Override
    public int hashCode() {
        return userList.stream().mapToInt(User::hashCode).sum();
    }
}