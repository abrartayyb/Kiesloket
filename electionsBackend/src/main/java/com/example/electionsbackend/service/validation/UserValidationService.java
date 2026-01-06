package com.example.electionsbackend.service.validation;

import com.example.electionsbackend.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

/**
 * Britt wrote these methods, I just added them here so others can implement them.
 */
@Service
public class UserValidationService {

    private final UserRepository userRepository;

    public UserValidationService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    /**
     * Check if
     * - email contains standard email components
     * - email exists in database already
     */
    public boolean checkEmailRegex(String email) {
        return email.matches("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$");
    }

    public boolean checkEmailExistence(String email) {
        return !userRepository.getUsersByEmail(email).isEmpty();
    }

    /**
     * Check if username exists in database already
     */
    public boolean checkUsernameExistence(String username) {
        return !userRepository.getUsersByUsername(username).isEmpty();
    }

    /**
     * Check if password is up to required standards
     * -- if double input for password/password check, check if passwords match
     * Returns the password requirements if the password is not up to standard.
     */
    public String checkPassword(String password) {


        // Check password requirements
        if (password.length() <8) {
            return "Het wachtwoord moet minimaal 8 tekens lang zijn.";
        }

        // check if fields match
        if (!password.matches(".*[A-Z].*")) {
            return "Het wachtwoord moet minimaal één hoofdletter bevatten.";
        }

        if (!password.matches(".*[a-z].*")) {
            return "Het wachtwoord moet minimaal één kleine letter bevatten.";
        }

        if (!password.matches(".*\\d.*")) {
            return "Het wachtwoord moet minimaal één cijfer betavtten.";
        }

        if (!password.matches(".*[!@#$%^&*()_+\\-=\\[\\]{};':\"\\\\|,.<>/?].*")) {
            return "Het wachtwoord moet minimaal één  speciaal teken bevatten.";
        }

        // All password checks passed
        return null; // password is correct
    }

    /**
     * Hash password using Argon
     * Note to self: Spring security not allowed.
     */
    public String hashPassword(String plainTextPassword) {
        de.mkammerer.argon2.Argon2 argon2 = de.mkammerer.argon2.Argon2Factory.create();
        try {
            // Use the newer method with char array
            char[] passwordChars = plainTextPassword.toCharArray();
            return argon2.hash(3, 65536, 1, passwordChars);
        } finally {
            // Wipe the password from memory for security
            argon2.wipeArray(plainTextPassword.toCharArray());
        }
    }

    public java.sql.Date generateExpiryDate(String password) {
        LocalDateTime expiryDateTime = LocalDateTime.now().plusDays(90);
        // Convert LocalDateTime to sql.Date properly
        return java.sql.Date.valueOf(expiryDateTime.toLocalDate());
    }

}
