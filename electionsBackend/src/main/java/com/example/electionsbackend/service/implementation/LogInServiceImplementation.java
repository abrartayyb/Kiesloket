package com.example.electionsbackend.service.implementation;

import com.example.electionsbackend.model.Password;
import com.example.electionsbackend.repository.PasswordRepository;
import com.example.electionsbackend.repository.UserRepository;
import com.example.electionsbackend.dto.request.LogInRequestDto;
import com.example.electionsbackend.dto.response.LogInResponseDto;
import com.example.electionsbackend.service.serviceInterface.LogInServiceInterface;
import org.springframework.stereotype.Service;

@Service
public class LogInServiceImplementation implements LogInServiceInterface {
    private final UserRepository userRepository;
    private final PasswordRepository passwordRepository;

    public LogInServiceImplementation(UserRepository userRepository, PasswordRepository passwordRepository) {
        this.userRepository = userRepository;
        this.passwordRepository = passwordRepository;
    }

    public LogInResponseDto logInUser(LogInRequestDto logInRequestDto) {
        LogInResponseDto logInResponseDto = new LogInResponseDto();

        // Validate user input and credentials
        if (!validateUserCredentials(logInRequestDto, logInResponseDto)) {
            return logInResponseDto; // Return early if validation fails
        }

        // Create session logic / assign session logic JWT here

        // If all successful
        logInResponseDto.setSuccess(true);
        logInResponseDto.setReturnMessage("Login successful! Redirecting to homepage.");
        return logInResponseDto;
    }

    private boolean validateUserCredentials(LogInRequestDto logInRequestDto, LogInResponseDto logInResponseDto) {
        // Check for empty fields
        if (!hasRequiredFields(logInRequestDto)) {
            logInResponseDto.setReturnMessage("Please fill out all fields.");
            logInResponseDto.setSuccess(false);
            return false;
        }

        // Check if user exists
        if (!userExists(logInRequestDto.getEmail())) {
            logInResponseDto.setReturnMessage("This account does not exist.");
            logInResponseDto.setSuccess(false);
            return false;
        }

        // Check password
        if (!isPasswordCorrect(logInRequestDto.getPassword(), logInRequestDto.getEmail())) {
            logInResponseDto.setReturnMessage("Incorrect password.");
            logInResponseDto.setSuccess(false);
            return false;
        }

        return true; // All validations passed
    }

    private boolean hasRequiredFields(LogInRequestDto logInRequestDto) {
        return logInRequestDto.getEmail() != null && !logInRequestDto.getEmail().trim().isEmpty() &&
                logInRequestDto.getPassword() != null && !logInRequestDto.getPassword().trim().isEmpty();
    }

    /**
     * Check if user exists in the database
     *
     * @param email the email to check
     * @return true if user exists, false otherwise
     */
    private boolean userExists(String email) {
        return !userRepository.getUsersByEmail(email).isEmpty();
    }

    /**
     * Verify if the provided password matches the stored password hash
     *
     * @param plainTextPassword the password provided by user
     * @param email             the user's email to find their stored password
     * @return true if password is correct, false otherwise
     */
    private boolean isPasswordCorrect(String plainTextPassword, String email) {
        try {
            Password storedPassword = passwordRepository.findByUserEmail(email);
            if (storedPassword == null) {
                return false;
            }

            String storedHash = storedPassword.getPassword();
            return verifyPassword(plainTextPassword, storedHash);
        } catch (Exception e) {
            // Log the exception in a real application
            return false;
        }
    }

    /**
     * Verify password against stored Argon2 hash
     *
     * @param plainTextPassword the plain text password to verify
     * @param storedHash        the stored Argon2 hash
     * @return true if password matches, false otherwise
     */
    private boolean verifyPassword(String plainTextPassword, String storedHash) {
        de.mkammerer.argon2.Argon2 argon2 = de.mkammerer.argon2.Argon2Factory.create();
        try {
            char[] passwordChars = plainTextPassword.toCharArray();
            return argon2.verify(storedHash, passwordChars);
        } finally {
            // Wipe the password from memory for security
            argon2.wipeArray(plainTextPassword.toCharArray());
        }
    }
}