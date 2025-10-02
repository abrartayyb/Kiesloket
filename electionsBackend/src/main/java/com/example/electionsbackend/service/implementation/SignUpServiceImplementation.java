package com.example.electionsbackend.service.implementation;

import com.example.electionsbackend.dto.response.SignUpResponseDto;
import com.example.electionsbackend.dto.request.SignUpRequestDto;
import com.example.electionsbackend.entity.Password;
import com.example.electionsbackend.entity.User;
import com.example.electionsbackend.entity.UserType;
import com.example.electionsbackend.repository.PasswordRepository;
import com.example.electionsbackend.repository.UserRepository;

import com.example.electionsbackend.service.serviceInterface.SignUpServiceInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.time.LocalDateTime;
import java.time.ZoneId;

/**
 * Service implementation for the signup page.
 * This class is responsible for handling the logic of the signup page.
 *
 * @author Britt Rood
 */

@Service
public class SignUpServiceImplementation implements SignUpServiceInterface {

    private SignUpRequestDto signUpRequestDto;
    private final UserRepository userRepository;
    private final PasswordRepository passwordRepository;
    private SignUpResponseDto signUpResponseDto;

    public SignUpServiceImplementation(UserRepository userRepository, PasswordRepository passwordRepository) {
        this.userRepository = userRepository;
        this.passwordRepository = passwordRepository;
    }

    /**
     * Function that calls on all the separate user input checks below.
     * Check user inputs:
     * - returns if all inputs are okay
     * - returns a specific error based on the input(s) that need changes
     */
    @Transactional
    @Override
    public SignUpResponseDto signUp(SignUpRequestDto signUpRequestDto) {
        SignUpResponseDto signUpResponseDto = new SignUpResponseDto();

        // Validate user input
        if (!checkUserInput(signUpRequestDto, signUpResponseDto)) {
            return signUpResponseDto;
        }

        // Create user
        if (!createUser(signUpRequestDto, signUpResponseDto)) {
            return signUpResponseDto;
        }

        // If everything was successful
        signUpResponseDto.setReturnMessage("Sign up successful! Redirecting to home page.");
        signUpResponseDto.setSuccess(true);
        return signUpResponseDto;
    }

    /**
     * Function that calls on all the separate user input checks below.
     * Check user inputs:
     * - returns true if all inputs are valid
     * - returns false and sets error message if validation fails
     */
    @Override
    public boolean checkUserInput(SignUpRequestDto signUpRequestDto, SignUpResponseDto signUpResponseDto) {
        // Check if any field is empty, return request for user to fill out all fields.
        if (requestContainsEmptyFieldsCheck(signUpRequestDto)) {
            signUpResponseDto.setReturnMessage("Please fill out all of the required fields.");
            signUpResponseDto.setSuccess(false);
            return false;
        }

        // Check email requirements
        if (!checkEmailRegex(signUpRequestDto.getEmail())) {
            signUpResponseDto.setReturnMessage("Please ensure email follows the correct format.");
            signUpResponseDto.setSuccess(false);
            return false;
        }

        // Check unique components
        if (checkEmailExistence(signUpRequestDto.getEmail())) {
            signUpResponseDto.setReturnMessage("Email is already in use.");
            signUpResponseDto.setSuccess(false);
            return false;
        }

        if (checkUsernameExistence(signUpRequestDto.getUsername())) {
            signUpResponseDto.setReturnMessage("Username is already in use");
            signUpResponseDto.setSuccess(false);
            return false;
        }

        if (!checkPassword(signUpRequestDto)) {
            signUpResponseDto.setSuccess(false);
            return false;
        }

        // All validations passed
        return true;
    }

    /**
     * Create user using the provided user input and hashed password.
     * Return true on success, false on failure
     */
    @Override
    public boolean createUser(SignUpRequestDto signUpRequestDto, SignUpResponseDto signUpResponseDto) {
        try {
            // Assign the user values that the user has provided in the signup request
            User user = new User();
            user.setEmail(signUpRequestDto.getEmail());
            user.setUserName(signUpRequestDto.getUsername());
            user.setUserType(assignUserType());
            user.setDateOfBirth(signUpRequestDto.getDateOfBirth());

            // Save user
            User savedUser = userRepository.save(user);

            // Create password for the user
            if (!createPassword(savedUser, signUpRequestDto.getPlainTextPassword(), signUpResponseDto)) {
                // If password creation fails, the created user is deleted
                // This is handled by the @Transactional
                return false;
            }

            return true;

        } catch (Exception e) {
            signUpResponseDto.setReturnMessage("Something went wrong during user creation. Please try again.");
            signUpResponseDto.setSuccess(false);
            return false;
        }
    }

    private boolean createPassword(User user, String plainTextPassword, SignUpResponseDto signUpResponseDto) {
        try {
            // Create and populate password
            Password password = new Password();
            password.setUserEmail(signUpRequestDto.getEmail());
            password.setPassword(hashPassword(plainTextPassword));
            password.setExpiresAt(generateExpiryDate());

            // Save password
            passwordRepository.save(password);
            return true;

        } catch (Exception e) {
            signUpResponseDto.setReturnMessage("Something went wrong during password creation. Please try again.");
            signUpResponseDto.setSuccess(false);
            return false;
        }
    }

    /**
     * Check for empty fields in the signup request.
     * Checks for empty value: null
     * Checks for empty / just whitespace
     * <p>
     * Note to self: trm removes spaces, is empty checks if results of that are empty.
     *
     * @param signUpRequest
     * @return boolean -- true if there are empty fields, false if everything is properly filled out.
     */
    private boolean requestContainsEmptyFieldsCheck(SignUpRequestDto signUpRequest) {
        return signUpRequest.getEmail() == null || signUpRequest.getEmail().trim().isEmpty() ||
                signUpRequest.getUsername() == null || signUpRequest.getUsername().trim().isEmpty() ||
                signUpRequest.getPlainTextPassword() == null || signUpRequest.getPlainTextPassword().trim().isEmpty() ||
                signUpRequest.getPlainTextPasswordRepeat() == null || signUpRequest.getPlainTextPasswordRepeat().trim().isEmpty();
    }

    /**
     * Check if
     * - email contains standard email components
     * - email exists in database already
     */
    private boolean checkEmailRegex(String email) {
        return false;
    }

    private boolean checkEmailExistence(String email) {
        return !userRepository.getUsersByEmail(email).isEmpty();
    }

    /**
     * Check if username exists in database already
     */
    private boolean checkUsernameExistence(String username) {
        return !userRepository.getUsersByUserName(username).isEmpty();
    }

    /**
     * Check if password is up to required standards
     * -- if double input for password/password check, check if passwords match
     */
    private boolean checkPassword(SignUpRequestDto signUpRequestDto) {
        String plainTextPassword = signUpRequestDto.getPlainTextPassword();
        String plainTextPasswordRepeat = signUpRequestDto.getPlainTextPasswordRepeat();

        // check if fields match
        if (!plainTextPassword.equals(plainTextPasswordRepeat)) {
            signUpResponseDto.setReturnMessage("Password inputs do not match.");
            return false;
        }

        // Check password requirements
        if (plainTextPassword.length() < 8) {
            signUpResponseDto.setReturnMessage("Password must be at least 8 characters long.");
            return false;
        }

        if (!plainTextPassword.matches(".*[A-Z].*")) {
            signUpResponseDto.setReturnMessage("Password must contain at least one uppercase letter.");
            return false;
        }

        if (!plainTextPassword.matches(".*[a-z].*")) {
            signUpResponseDto.setReturnMessage("Password must contain at least one lowercase letter.");
            return false;
        }

        if (!plainTextPassword.matches(".*\\d.*")) {
            signUpResponseDto.setReturnMessage("Password must contain at least one number.");
            return false;
        }

        if (!plainTextPassword.matches(".*[!@#$%^&*()_+\\-=\\[\\]{};':\"\\\\|,.<>\\/?].*")) {
            signUpResponseDto.setReturnMessage("Password must contain at least one special character.");
            return false;
        }

        // All password checks passed
        return true;
    }

    /**
     * Check if date of birth is realistic:
     * - Can't be date in future
     * - Can't be more than a certain amount of years in the past? // TODO discuss with team
     */
    private boolean checkDateOfBirth() {
        return false;
    }

    /**
     * Hash password, crated using Argon
     * <p>
     * TODO // fix
     */
    private String hashPassword(String plainTextPassword) {
        String hashedPassword = signUpRequestDto.getPlainTextPassword();

        return hashedPassword;
    }

    /**
     * Get current date and add the amount of time before user will need to reset password
     * (create the password expiry time)
     * <p>
     * Password should expire 90 days from the current date - localized to users timezone
     * <p>
     * Makes the Date a sql date as that is what the models expect.
     */
    private java.sql.Date generateExpiryDate() {
        LocalDateTime expiryDateTime = LocalDateTime.now().plusDays(90);
        return (java.sql.Date) Date.from(expiryDateTime.atZone(ZoneId.systemDefault()).toInstant());
    }

    /**
     * Assign default UserType to user: User
     */
    private UserType assignUserType() {
        return UserType.user;
    }
}
