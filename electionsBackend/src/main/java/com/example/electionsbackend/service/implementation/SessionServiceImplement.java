package com.example.electionsbackend.service.implementation;

import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.example.electionsbackend.authentication.JWToken;
import com.example.electionsbackend.model.User;
import com.example.electionsbackend.model.UserType;
import com.example.electionsbackend.repository.UserRepository;
import com.example.electionsbackend.service.serviceInterface.SessionServiceInterface;

import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.MalformedJwtException;

/**
 * Service implementation for handling sessions.
 * This class is responsible for handling the session logic.
 *
 * @author Britt Rood
 */
@Service
public class SessionServiceImplement implements SessionServiceInterface {

    private final UserRepository userRepository;

    @Value("${app.jwt.secret}")
    private String jwtSecret;

    @Value("${app.jwt.issuer}")
    private String jwtIssuer;

    @Value("${app.jwt.expiration}")
    private int jwtExpiration;

    public SessionServiceImplement(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    /**
     * Create and assign session
     * -- Session should last as configured in application properties
     */
    @Override
    public String createSession(User user) {
        // Defensive checks to give clear errors when configuration or inputs are missing
        if (user == null) {
            throw new IllegalArgumentException("Cannot create session: user is null");
        }
        if (jwtSecret == null || jwtSecret.isBlank()) {
            throw new IllegalStateException("Cannot create session: JWT secret is not configured (app.jwt.secret)");
        }
        // Uses username as the unique identifier - no need for separate account ID
        JWToken jwToken = new JWToken(user.getUsername(), user.getUserType());
        return jwToken.encode(jwtIssuer, jwtSecret, jwtExpiration);
    }

    /**
     * Decode and validate JWT-token
     */
    @Override
    public JWToken validateToken(String token) {
        try {
            return JWToken.decode(token, jwtIssuer, jwtSecret);
        } catch (ExpiredJwtException | MalformedJwtException e) {
            throw new RuntimeException("Invalid or expired token: " + e.getMessage());
        }
    }

    /**
     * Get users user type from session, for user permissions used in other functionalities.
     */
    @Override
    public UserType getUserTypeFromSession(String token) {
        JWToken jwToken = validateToken(token);
        List<User> users = userRepository.getUsersByUsername(jwToken.getCallName());
        if (!users.isEmpty()) {
            return users.get(0).getUserType();
        }
        throw new RuntimeException("User not found");
    }

    /**
     * Get username from session
     */
    @Override
    public String getUsernameFromSession(String token) {
        JWToken jwToken = validateToken(token);
        return jwToken.getCallName();
    }

    /**
     * Check if token is valid and not expired
     */
    @Override
    public boolean isTokenValid(String token) {
        try {
            validateToken(token);
            return true;
        } catch (RuntimeException e) {
            return false;
        }
    }
}