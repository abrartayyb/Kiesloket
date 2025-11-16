package com.example.electionsbackend.serviceTests;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

import java.util.Collections;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;

import com.example.electionsbackend.authentication.JWToken;
import com.example.electionsbackend.model.User;
import com.example.electionsbackend.model.UserType;
import com.example.electionsbackend.repository.UserRepository;
import com.example.electionsbackend.service.implementation.SessionServiceImplement;

@ExtendWith(MockitoExtension.class)
class SessionServiceImplementationTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private SessionServiceImplement sessionService;

    private User validUser;
    private final String JWT_SECRET = "testSecret123!@#$%^&*()_+testSecret123!@#$%^&*()_+This_is_A_very_secret_key";
    private final String JWT_ISSUER = "test-issuer";
    private final int JWT_EXPIRATION = 3600; // 1 hour in seconds

    @BeforeEach
    void setUp() {
        // Set up JWT configuration using reflection since @Value can't easily be mocked
        ReflectionTestUtils.setField(sessionService, "jwtSecret", JWT_SECRET);
        ReflectionTestUtils.setField(sessionService, "jwtIssuer", JWT_ISSUER);
        ReflectionTestUtils.setField(sessionService, "jwtExpiration", JWT_EXPIRATION);

        // Set up a valid user
        validUser = new User();
        validUser.setUsername("testUser");
        validUser.setUserType(UserType.user);
    }

    @Nested
    @DisplayName("Create Session Tests")
    class CreateSessionTests {

        @Test
        @DisplayName("Should create valid session token for valid user")
        void shouldCreateValidSessionToken() {
            String token = sessionService.createSession(validUser);

            assertNotNull(token);
            assertFalse(token.isEmpty());
            assertTrue(sessionService.isTokenValid(token));

            // Verify the token contains expected user information
            JWToken decoded = sessionService.validateToken(token);
            assertEquals(validUser.getUsername(), decoded.getCallName());
        }

        @Test
        @DisplayName("Should throw IllegalArgumentException when user is null")
        void shouldThrowExceptionForNullUser() {
            Exception exception = assertThrows(IllegalArgumentException.class, () -> {
                sessionService.createSession(null);
            });
            assertEquals("Cannot create session: user is null", exception.getMessage());
        }
    }

    @Nested
    @DisplayName("Token Validation Tests")
    class TokenValidationTests {

        @Test
        @DisplayName("Should validate correctly formatted token")
        void shouldValidateCorrectToken() {
            String token = sessionService.createSession(validUser);
            JWToken decoded = sessionService.validateToken(token);

            assertNotNull(decoded);
            assertEquals(validUser.getUsername(), decoded.getCallName());
        }

        @Test
        @DisplayName("Should throw exception for malformed token")
        void shouldThrowExceptionForMalformedToken() {
            String malformedToken = "malformed.token.here";

            Exception exception = assertThrows(RuntimeException.class, () -> {
                sessionService.validateToken(malformedToken);
            });
            assertTrue(exception.getMessage().contains("Invalid or expired token"));
        }

        @Test
        @DisplayName("Should return true for valid token")
        void shouldReturnTrueForValidToken() {
            String token = sessionService.createSession(validUser);
            assertTrue(sessionService.isTokenValid(token));
        }

        @Test
        @DisplayName("Should return false for invalid token")
        void shouldReturnFalseForInvalidToken() {
            assertFalse(sessionService.isTokenValid("invalid.token.here"));
        }
    }

    @Nested
    @DisplayName("User Information Retrieval Tests")
    class UserInformationTests {

        @Test
        @DisplayName("Should retrieve correct username from token")
        void shouldRetrieveCorrectUsername() {
            String token = sessionService.createSession(validUser);
            String username = sessionService.getUsernameFromSession(token);

            assertEquals(validUser.getUsername(), username);
        }

        @Test
        @DisplayName("Should retrieve correct user type from token")
        void shouldRetrieveCorrectUserType() {
            // Setup mock repository response
            when(userRepository.getUsersByUsername(validUser.getUsername()))
                    .thenReturn(List.of(validUser));

            String token = sessionService.createSession(validUser);
            UserType userType = sessionService.getUserTypeFromSession(token);

            assertEquals(validUser.getUserType(), userType);
        }

        @Test
        @DisplayName("Should throw exception when user not found for user type")
        void shouldThrowExceptionWhenUserNotFoundForType() {
            // Setup mock repository to return empty list
            when(userRepository.getUsersByUsername(anyString()))
                    .thenReturn(Collections.emptyList());

            String token = sessionService.createSession(validUser);

            Exception exception = assertThrows(RuntimeException.class, () -> {
                sessionService.getUserTypeFromSession(token);
            });
            assertEquals("User not found", exception.getMessage());
        }
    }
}