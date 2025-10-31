package com.example.electionsbackend.serviceTests;

import java.sql.Date;
import java.time.LocalDate;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.example.electionsbackend.service.implementation.SignUpServiceImplementation;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import static org.mockito.ArgumentMatchers.any;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;

import com.example.electionsbackend.dto.request.SignUpRequestDto;
import com.example.electionsbackend.dto.response.SignUpResponseDto;
import com.example.electionsbackend.model.User;
import com.example.electionsbackend.repository.PasswordRepository;
import com.example.electionsbackend.repository.UserRepository;

@ExtendWith(MockitoExtension.class)
class SignUpServiceImplementationTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordRepository passwordRepository;

    @InjectMocks
    private SignUpServiceImplementation signUpService;

    private SignUpRequestDto validRequest;

    @BeforeEach
    void setUp() {
        validRequest = new SignUpRequestDto();
        validRequest.setEmail("test@example.com");
        validRequest.setUsername("testuser");
        validRequest.setPlainTextPassword("Password123!");
        validRequest.setPlainTextPasswordRepeat("Password123!");
        validRequest.setDateOfBirth(Date.valueOf(LocalDate.of(2000, 1, 1)));
    }

    @Nested
    @DisplayName("Input Validation Tests")
    class InputValidationTests {

        @Test
        @DisplayName("Should reject empty email")
        void shouldRejectEmptyEmail() {
            validRequest.setEmail("");
            SignUpResponseDto response = signUpService.signUp(validRequest);

            assertFalse(response.isSuccess());
            assertEquals("Please fill out all of the required fields.", response.getReturnMessage());
        }

        @Test
        @DisplayName("Should reject invalid email format")
        void shouldRejectInvalidEmailFormat() {
            validRequest.setEmail("invalid-email");
            SignUpResponseDto response = signUpService.signUp(validRequest);

            assertFalse(response.isSuccess());
            assertEquals("Please ensure email follows the correct format.", response.getReturnMessage());
        }

        @Test
        @DisplayName("Should reject password without uppercase")
        void shouldRejectPasswordWithoutUppercase() {
            validRequest.setPlainTextPassword("password123!");
            validRequest.setPlainTextPasswordRepeat("password123!");
            SignUpResponseDto response = signUpService.signUp(validRequest);

            assertFalse(response.isSuccess());
            assertEquals("Password must contain at least one uppercase letter.", response.getReturnMessage());
        }

        @Test
        @DisplayName("Should reject password without lowercase")
        void shouldRejectPasswordWithoutLowercase() {
            validRequest.setPlainTextPassword("PASSWORD123!");
            validRequest.setPlainTextPasswordRepeat("PASSWORD123!");
            SignUpResponseDto response = signUpService.signUp(validRequest);

            assertFalse(response.isSuccess());
            assertEquals("Password must contain at least one lowercase letter.", response.getReturnMessage());
        }

        @Test
        @DisplayName("Should reject password without number")
        void shouldRejectPasswordWithoutNumber() {
            validRequest.setPlainTextPassword("Password!");
            validRequest.setPlainTextPasswordRepeat("Password!");
            SignUpResponseDto response = signUpService.signUp(validRequest);

            assertFalse(response.isSuccess());
            assertEquals("Password must contain at least one number.", response.getReturnMessage());
        }

        @Test
        @DisplayName("Should reject mismatched passwords")
        void shouldRejectMismatchedPasswords() {
            validRequest.setPlainTextPasswordRepeat("DifferentPassword123!");
            SignUpResponseDto response = signUpService.signUp(validRequest);

            assertFalse(response.isSuccess());
            assertEquals("Password inputs do not match.", response.getReturnMessage());
        }

        @Test
        @DisplayName("Should reject future date of birth")
        void shouldRejectFutureDateOfBirth() {
            validRequest.setDateOfBirth(Date.valueOf(LocalDate.now().plusDays(1)));
            SignUpResponseDto response = signUpService.signUp(validRequest);

            assertFalse(response.isSuccess());
            assertTrue(response.getReturnMessage().contains("date of birth"));
        }
    }

    @Nested
    @DisplayName("Duplicate Check Tests")
    class DuplicateCheckTests {

        @Test
        @DisplayName("Should reject existing email")
        void shouldRejectExistingEmail() {
            when(userRepository.getUsersByEmail(validRequest.getEmail()))
                    .thenReturn(List.of(new User()));

            SignUpResponseDto response = signUpService.signUp(validRequest);

            assertFalse(response.isSuccess());
            assertEquals("Email is already in use.", response.getReturnMessage());
        }

        @Test
        @DisplayName("Should reject existing username")
        void shouldRejectExistingUsername() {
            when(userRepository.getUsersByEmail(validRequest.getEmail()))
                    .thenReturn(Collections.emptyList());
            when(userRepository.getUsersByUserName(validRequest.getUsername()))
                    .thenReturn(List.of(new User()));

            SignUpResponseDto response = signUpService.signUp(validRequest);

            assertFalse(response.isSuccess());
            assertEquals("Username is already in use", response.getReturnMessage());
        }
    }

    @Nested
    @DisplayName("Successful Registration Tests")
    class SuccessfulRegistrationTests {

        @Test
        @DisplayName("Should successfully register valid user")
        void shouldRegisterValidUser() {
            // Setup repository mocks
            when(userRepository.getUsersByEmail(any())).thenReturn(Collections.emptyList());
            when(userRepository.getUsersByUserName(any())).thenReturn(Collections.emptyList());
            when(userRepository.save(any())).thenAnswer(i -> i.getArguments()[0]);
            when(passwordRepository.save(any())).thenAnswer(i -> i.getArguments()[0]);

            // Perform signup
            SignUpResponseDto response = signUpService.signUp(validRequest);

            // Verify success
            assertTrue(response.isSuccess());
            assertEquals("Sign up successful! Redirecting to home page.", response.getReturnMessage());

            // Verify interactions
            verify(userRepository).save(any());
            verify(passwordRepository).save(any());
        }
    }

    @Nested
    @DisplayName("Error Handling Tests")
    class ErrorHandlingTests {

        @Test
        @DisplayName("Should handle database error during user creation")
        void shouldHandleDatabaseError() {
            // Setup repository mocks for failure scenario
            when(userRepository.getUsersByEmail(any())).thenReturn(Collections.emptyList());
            when(userRepository.getUsersByUserName(any())).thenReturn(Collections.emptyList());
            when(userRepository.save(any())).thenThrow(new RuntimeException("Database error"));

            // Perform signup
            SignUpResponseDto response = signUpService.signUp(validRequest);

            // Verify error handling
            assertFalse(response.isSuccess());
            assertEquals("Something went wrong during user creation. Please try again.", response.getReturnMessage());
        }
    }
}