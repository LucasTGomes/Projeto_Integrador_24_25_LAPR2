package pt.ipp.isep.dei.Sprint3.domain;

import java.util.Objects;

/**
 * Represents a user identified by an email.
 */
public class User {
    private final String email;

    /**
     * Constructs a User instance with the specified email.
     *
     * @param email The email of the user.
     */
    public User(String email) {
        this.email = email;
    }

    /**
     * Indicates whether some other object is "equal to" this one.
     * Two User objects are considered equal if their emails are equal.
     *
     * @param o The reference object with which to compare.
     * @return True if this object is the same as the obj argument; false otherwise.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof User)) {
            return false;
        }
        User employee = (User) o;
        return email.equals(employee.email);
    }

    /**
     * Returns a hash code value for the user, based on the email.
     *
     * @return A hash code value for this user.
     */
    @Override
    public int hashCode() {
        return Objects.hash(email);
    }

    /**
     * Checks if the user has the specified email.
     *
     * @param email The email to check against this user's email.
     * @return True if the emails are equal; false otherwise.
     */
    public boolean hasEmail(String email) {
        return this.email.equals(email);
    }

    /**
     * Creates and returns a copy (clone) of this User instance.
     *
     * @return A new User object with the same email as this one.
     */
    public User clone() {
        return new User(this.email);
    }
}