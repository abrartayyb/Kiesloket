package com.example.electionsbackend.service.implementation;

import org.springframework.stereotype.Service;

/**
 * Service implementation for the signup page.
 * This class is responsible for handling the logic of the signup page.
 *
 * @author Britt Rood
 */

@Service
public class SignUpServiceImplementation {
    /**
     * Function that calls on all of teh separate user input checks below.
     * Check user inputs:
     * - returns if all inputs are okay
     * - returns a specific error based on the input(s) that need changes
     */

    /**
     * Check if
     * - email contains standard email components
     * - email exists in database already
     */

    /**
     * Check if username exists in database already
     */

    /**
     * Check if password is up to required standards
     * -- if double input for password/password check, check if passwords match
     *
     * TODO discuss with team
     */

    /**
     * Check if date of birth is realistic:
     * - Can't be date in future
     * - Can't be more than a certain amount of years in the past? // TODO discuss with team
     */

    /**
     * Hash password,
     * Salt + bcrypt or argon?
     */

    /**
     * Get current date and add the amount of time before user will need to reset password
     * (create the password expiry time) // TODO discuss with team
     */

    /**
     * Assign default UserType to user: User
     */
}
