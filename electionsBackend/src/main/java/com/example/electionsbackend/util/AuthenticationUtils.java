package com.example.electionsbackend.util;

import com.example.electionsbackend.model.User;
import com.example.electionsbackend.service.serviceInterface.UserServiceInterface;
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

    @Autowired
    private UserServiceInterface userService;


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

        String jwtToken = authorizationHeader.replace("Bearer ", "");
        String username = sessionServiceInterface.getUsernameFromSession(jwtToken);

        if (username == null) {
            return AuthenticationResult.error(
                    ResponseEntity.status(HttpStatusCode.valueOf(401))
                            .body("User not authenticated")
            );
        }

        User user = userService.findByUsername(username);
        if (user == null) {
            return AuthenticationResult.error(
                    ResponseEntity.status(HttpStatusCode.valueOf(401))
                            .body("User not found")
            );
        }

        return AuthenticationResult.success(username, user);
    }


    /**
     * Result class to hold either successful authentication (username) or error response
     */
    public static class AuthenticationResult {
        private final String username;
        private final User user;
        private final ResponseEntity<?> errorResponse;
        private final boolean isAuthenticated;

        private AuthenticationResult(String username, User user, ResponseEntity<?> errorResponse, boolean isAuthenticated) {
            this.username = username;
            this.user = user;
            this.errorResponse = errorResponse;
            this.isAuthenticated = isAuthenticated;
        }

        public static AuthenticationResult success(String username, User user) {
            return new AuthenticationResult(username, user, null, true);
        }

        public static AuthenticationResult error(ResponseEntity<?> errorResponse) {
            return new AuthenticationResult(null, null, errorResponse, false);
        }

        public boolean isAuthenticated() {
            return isAuthenticated;
        }

        public String getUsername() {
            return username;
        }

        public User getUser() {
            return user;
        }


        public ResponseEntity<?> getErrorResponse() {
            return errorResponse;
        }
    }
}