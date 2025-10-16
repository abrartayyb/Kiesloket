package com.example.electionsbackend.service.serviceInterface;

import com.example.electionsbackend.authentication.JWToken;
import com.example.electionsbackend.model.User;
import com.example.electionsbackend.model.UserType;

/**
 * Service interface for handling sessions.
 *
 * @author Britt Rood
 */
public interface SessionServiceInterface {

    /**
     * Create and assign session
     * Session duration is configured in application properties
     *
     * @param user The user to create a session for
     * @return JWT token string
     */
    String createSession(User user);

    /**
     * Decode and validate JWT token
     *
     * @param token The JWT token to decode
     * @return JWToken object with user information
     */
    JWToken validateToken(String token);

    /**
     * Get user type from session, for user permissions used in other
     * functionalities.
     *
     * @param token The JWT token
     * @return UserType of the authenticated user
     */
    UserType getUserTypeFromSession(String token);

    /**
     * Get username from session
     *
     * @param token The JWT token
     * @return Username of the authenticated user
     */
    String getUsernameFromSession(String token);

    /**
     * Check if token is valid and not expired
     *
     * @param token The JWT token to validate
     * @return true if token is valid, false otherwise
     */
    boolean isTokenValid(String token);
}
