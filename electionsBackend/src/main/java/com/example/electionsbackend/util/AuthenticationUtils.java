package com.example.electionsbackend.util;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import com.example.electionsbackend.service.serviceInterface.SessionServiceInterface;

/**
 * Utility class for handling common authentication operations
 * Helps avoid duplicate authentication code across controllers
 */
@Component
public class AuthenticationUtils {

    @Autowired
    private SessionServiceInterface sessionServiceInterface;

    /**
     * Extracts username from Authorization header and validates authentication
     *
     * @param authorizationHeader The Authorization header containing Bearer token
     * @return AuthenticationResult containing either the username or error response
     */
    public AuthenticationResult authenticateUser(String authorizationHeader) {
        if (authorizationHeader == null || !authorizationHeader.startsWith("Bearer ")) {
            return AuthenticationResult.error(
                    ResponseEntity.status(HttpStatusCode.valueOf(401))
                            .body("Missing or invalid Authorization header")
            );
        }

        // Remove "Bearer " from token
        String jwtToken = authorizationHeader.replace("Bearer ", "");

        // Get username from session using session service
        String username = sessionServiceInterface.getUsernameFromSession(jwtToken);
        if (username == null) {
            return AuthenticationResult.error(
                    ResponseEntity.status(HttpStatusCode.valueOf(401))
                            .body("User not authenticated")
            );
        }

        return AuthenticationResult.success(username);
    }

    /**
     * Result class to hold either successful authentication (username) or error response
     */
    public static class AuthenticationResult {
        private final String username;
        private final ResponseEntity<?> errorResponse;
        private final boolean isAuthenticated;

        private AuthenticationResult(String username, ResponseEntity<?> errorResponse, boolean isAuthenticated) {
            this.username = username;
            this.errorResponse = errorResponse;
            this.isAuthenticated = isAuthenticated;
        }

        public static AuthenticationResult success(String username) {
            return new AuthenticationResult(username, null, true);
        }

        public static AuthenticationResult error(ResponseEntity<?> errorResponse) {
            return new AuthenticationResult(null, errorResponse, false);
        }

        public boolean isAuthenticated() {
            return isAuthenticated;
        }

        public String getUsername() {
            return username;
        }

        public ResponseEntity<?> getErrorResponse() {
            return errorResponse;
        }
    }
}