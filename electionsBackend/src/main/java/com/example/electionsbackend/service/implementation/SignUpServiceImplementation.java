package com.example.electionsbackend.service.implementation;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import com.example.electionsbackend.dto.request.SignUpRequestDto;
import com.example.electionsbackend.dto.response.SignUpResponseDto;
import com.example.electionsbackend.model.Password;
import com.example.electionsbackend.model.User;
import com.example.electionsbackend.model.UserType;
import com.example.electionsbackend.repository.PasswordRepository;
import com.example.electionsbackend.repository.UserRepository;
import com.example.electionsbackend.service.serviceInterface.SignUpServiceInterface;

/**
 * Service implementation for the signup page.
 * This class is responsible for handling the logic of the signup page.
 *
 * @author Britt Rood
 */

@Service
public class SignUpServiceImplementation implements SignUpServiceInterface {

    private final UserRepository userRepository;
    private final PasswordRepository passwordRepository;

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

        if (!checkDateOfBirth(signUpRequestDto)) {
            signUpResponseDto.setReturnMessage(
                    "Please choose a date of birth that follows these requirements: the selected date cannot be in the future or more than 115 years in the past.");
            signUpResponseDto.setSuccess(false);
            return false;
        }

        if (!checkPassword(signUpRequestDto, signUpResponseDto)) {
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
            // If password creation fails, the created user should be deleted
            return createPassword(savedUser, signUpRequestDto.getPlainTextPassword(), signUpResponseDto);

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
            password.setUserEmail(user.getEmail());
            password.setUserName(user.getUserName());
            password.setPassword(hashPassword(plainTextPassword));
            password.setExpiresAt(generateExpiryDate());

            // Save password
            passwordRepository.save(password);
            return true;

        } catch (Exception e) {
            signUpResponseDto.setReturnMessage("Something went wrong during password creation. Please try again.");
            signUpResponseDto.setSuccess(false);
            userRepository.delete(user);
            return false;
        }
    }

    /**
     * Check for empty fields in the signup request.
     * Checks for empty value: null
     * Checks for empty / just whitespace
     * <p>
     * Note to self: trm removes spaces, is empty checks if results of that are
     * empty.
     *
     * @return boolean -- true if there are empty fields, false if everything is
     * properly filled out.
     */
    private boolean requestContainsEmptyFieldsCheck(SignUpRequestDto signUpRequest) {
        return signUpRequest.getEmail() == null || signUpRequest.getEmail().trim().isEmpty() ||
                signUpRequest.getUsername() == null || signUpRequest.getUsername().trim().isEmpty() ||
                signUpRequest.getPlainTextPassword() == null || signUpRequest.getPlainTextPassword().trim().isEmpty() ||
                signUpRequest.getPlainTextPasswordRepeat() == null
                || signUpRequest.getPlainTextPasswordRepeat().trim().isEmpty();
    }

    /**
     * Check if
     * - email contains standard email components
     * - email exists in database already
     */
    private boolean checkEmailRegex(String email) {
        return email.matches("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$");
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
    private boolean checkPassword(SignUpRequestDto signUpRequestDto, SignUpResponseDto signUpResponseDto) {
        String plainTextPassword = signUpRequestDto.getPlainTextPassword();
        String plainTextPasswordRepeat = signUpRequestDto.getPlainTextPasswordRepeat();

        // check if fields match
        if (!plainTextPassword.equals(plainTextPasswordRepeat)) {
            signUpResponseDto.setReturnMessage("Password inputs do not match.");
            signUpResponseDto.setSuccess(false);
            return false;
        }

        // Check password requirements
        if (plainTextPassword.length() < 8) {
            signUpResponseDto.setReturnMessage("Password must be at least 8 characters long.");
            signUpResponseDto.setSuccess(false);
            return false;
        }

        if (!plainTextPassword.matches(".*[A-Z].*")) {
            signUpResponseDto.setReturnMessage("Password must contain at least one uppercase letter.");
            signUpResponseDto.setSuccess(false);
            return false;
        }

        if (!plainTextPassword.matches(".*[a-z].*")) {
            signUpResponseDto.setReturnMessage("Password must contain at least one lowercase letter.");
            signUpResponseDto.setSuccess(false);
            return false;
        }

        if (!plainTextPassword.matches(".*\\d.*")) {
            signUpResponseDto.setReturnMessage("Password must contain at least one number.");
            signUpResponseDto.setSuccess(false);
            return false;
        }

        if (!plainTextPassword.matches(".*[!@#$%^&*()_+\\-=\\[\\]{};':\"\\\\|,.<>/?].*")) {
            signUpResponseDto.setReturnMessage("Password must contain at least one special character.");
            signUpResponseDto.setSuccess(false);
            return false;
        }

        // All password checks passed
        return true;
    }

    /**
     * Check if date of birth is realistic:
     * - Can't be date in future
     * - Can't be more than a certain amount of years (115) in the past (maxDate)
     */
    private boolean checkDateOfBirth(SignUpRequestDto signUpRequestDto) {
        LocalDate currentDate = LocalDate.now();

        // Calculate max past date (115 years ago)
        LocalDate maxPastDate = currentDate.minusYears(115);

        // Convert sql.Date to LocalDate for comparison
        java.sql.Date sqlDateOfBirth = signUpRequestDto.getDateOfBirth();
        if (sqlDateOfBirth == null) {
            return false; // Date of birth is required
        }

        LocalDate dateOfBirth = sqlDateOfBirth.toLocalDate();

        // Check if date is in the future or too far in the past
        return !dateOfBirth.isAfter(currentDate) && !dateOfBirth.isBefore(maxPastDate);
    }

    /**
     * Hash password using Argon
     * Note to self: Spring security not allowed.
     */
    private String hashPassword(String plainTextPassword) {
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

    /**
     * Get current date and add the amount of time before user will need to reset
     * password
     * (create the password expiry time)
     * <p>
     * Password should expire 90 days from the current date - localized to users
     * timezone
     * <p>
     * Makes the Date a sql date as that is what the models expect.
     */
    private java.sql.Date generateExpiryDate() {
        LocalDateTime expiryDateTime = LocalDateTime.now().plusDays(90);
        // Convert LocalDateTime to sql.Date properly
        return java.sql.Date.valueOf(expiryDateTime.toLocalDate());
    }

    /**
     * Assign default UserType to user: User
     */
    private UserType assignUserType() {
        return UserType.user;
    }
}
