package com.example.electionsbackend.serviceTests;

import java.sql.Date;
import java.time.LocalDate;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;

import static org.mockito.Mockito.when;

import org.mockito.junit.jupiter.MockitoExtension;

import com.example.electionsbackend.service.implementation.LogInServiceImplementation;
import com.example.electionsbackend.dto.request.LogInRequestDto;
import com.example.electionsbackend.dto.response.LogInResponseDto;
import com.example.electionsbackend.model.Password;
import com.example.electionsbackend.model.User;
import com.example.electionsbackend.model.UserType;
import com.example.electionsbackend.repository.PasswordRepository;
import com.example.electionsbackend.repository.UserRepository;

@ExtendWith(MockitoExtension.class)
class LogInServiceImplementationTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordRepository passwordRepository;

    @InjectMocks
    private LogInServiceImplementation logInService;

    private LogInRequestDto validRequest;
    private User validUser;
    private Password validPassword;
    private final String plainPassword = "Password123!";

    /**
     * Hash plain password for test
     * @param password
     * @return
     */
    private String hashPassword(String password) {
        de.mkammerer.argon2.Argon2 argon2 = de.mkammerer.argon2.Argon2Factory.create();
        try {
            // Use the same parameters as the service: t=3, m=65536, p=1
            return argon2.hash(3, 65536, 1, password.toCharArray());
        } finally {
            // Clean up
            argon2.wipeArray(password.toCharArray());
        }
    }

    private String hashedPassword;

    @BeforeEach
    void setUp() {
        // Generate hash
        hashedPassword = hashPassword(plainPassword);

        // Set up a valid user
        validUser = new User();
        validUser.setEmail("test@example.com");
        validUser.setUserName("testUser");
        validUser.setDateOfBirth(Date.valueOf(LocalDate.of(2000, 1, 1)));
        validUser.setUserType(UserType.user);

        // Set up a valid password record
        validPassword = new Password();
        validPassword.setUserEmail(validUser.getEmail());
        validPassword.setUserName(validUser.getUserName());
        validPassword.setPassword(hashedPassword);
        validPassword.setExpiresAt(Date.valueOf(LocalDate.now().plusDays(90)));

        // Set up a valid login request
        validRequest = new LogInRequestDto();
        validRequest.setEmail("test@example.com");
        validRequest.setPassword(plainPassword);
    }

    @Nested
    @DisplayName("Input Validation Tests")
    class InputValidationTests {

        @Test
        @DisplayName("Should reject empty email")
        void shouldRejectEmptyEmail() {
            validRequest.setEmail("");
            LogInResponseDto response = logInService.logInUser(validRequest);

            assertFalse(response.isSuccess());
            assertEquals("Please fill out all fields.", response.getReturnMessage());
        }

        @Test
        @DisplayName("Should reject empty password")
        void shouldRejectEmptyPassword() {
            validRequest.setPassword("");
            LogInResponseDto response = logInService.logInUser(validRequest);

            assertFalse(response.isSuccess());
            assertEquals("Please fill out all fields.", response.getReturnMessage());
        }

        @Test
        @DisplayName("Should reject null email")
        void shouldRejectNullEmail() {
            validRequest.setEmail(null);
            LogInResponseDto response = logInService.logInUser(validRequest);

            assertFalse(response.isSuccess());
            assertEquals("Please fill out all fields.", response.getReturnMessage());
        }

        @Test
        @DisplayName("Should reject null password")
        void shouldRejectNullPassword() {
            validRequest.setPassword(null);
            LogInResponseDto response = logInService.logInUser(validRequest);

            assertFalse(response.isSuccess());
            assertEquals("Please fill out all fields.", response.getReturnMessage());
        }
    }

    @Nested
    @DisplayName("Authentication Tests")
    class AuthenticationTests {

        @Test
        @DisplayName("Should successfully authenticate valid credentials")
        void shouldAuthenticateValidCredentials() {
            // Setup repository responses
            when(userRepository.getUsersByEmail(validRequest.getEmail()))
                    .thenReturn(List.of(validUser));
            when(passwordRepository.findByUserEmail(validRequest.getEmail()))
                    .thenReturn(validPassword);

            // Perform login
            LogInResponseDto response = logInService.logInUser(validRequest);

            // Verify success
            assertTrue(response.isSuccess());
            assertEquals("Login successful! Redirecting to homepage.", response.getReturnMessage());
        }

        @Test
        @DisplayName("Should reject non-existent user")
        void shouldRejectNonExistentUser() {
            // Setup repository to return empty list (user not found)
            when(userRepository.getUsersByEmail(validRequest.getEmail()))
                    .thenReturn(Collections.emptyList());

            // Perform login
            LogInResponseDto response = logInService.logInUser(validRequest);

            // Verify failure
            assertFalse(response.isSuccess());
            assertEquals("This account does not exist.", response.getReturnMessage());
        }

        @Test
        @DisplayName("Should reject incorrect password")
        void shouldRejectIncorrectPassword() {
            // Setup repository responses
            when(userRepository.getUsersByEmail(validRequest.getEmail()))
                    .thenReturn(List.of(validUser));
            when(passwordRepository.findByUserEmail(validRequest.getEmail()))
                    .thenReturn(validPassword);

            // Modify request to have wrong password
            validRequest.setPassword("WrongPassword123!");

            // Perform login
            LogInResponseDto response = logInService.logInUser(validRequest);

            // Verify failure
            assertFalse(response.isSuccess());
            assertEquals("Incorrect password.", response.getReturnMessage());
        }
    }

    @Nested
    @DisplayName("Error Handling Tests")
    class ErrorHandlingTests {

        @Test
        @DisplayName("Should handle database error gracefully")
        void shouldHandleDatabaseError() {
            // Mock the user repository to throw an exception
            when(userRepository.getUsersByEmail(validRequest.getEmail()))
                    .thenThrow(new RuntimeException("Database connection failed"));

            // Perform login
            LogInResponseDto response = logInService.logInUser(validRequest);

            // Verify error handling
            assertFalse(response.isSuccess());
            assertEquals("An unexpected error occurred. Please try again later.", response.getReturnMessage());
        }

        @Test
        @DisplayName("Should handle missing password record")
        void shouldHandleMissingPasswordRecord() {
            // Setup repository responses
            when(userRepository.getUsersByEmail(validRequest.getEmail()))
                    .thenReturn(List.of(validUser));
            when(passwordRepository.findByUserEmail(validRequest.getEmail()))
                    .thenReturn(null);

            // Perform login
            LogInResponseDto response = logInService.logInUser(validRequest);

            // Verify error handling
            assertFalse(response.isSuccess());
            assertEquals("Incorrect password.", response.getReturnMessage());
        }
    }
}