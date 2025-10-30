package com.example.electionsbackend.authentication;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Interceptor to add fresh JWT tokens to response headers
 * This can be used to refresh tokens on successful API calls
 */
@Component
public class JWTResponseInterceptor implements HandlerInterceptor {

    @Value("${app.jwt.secret}")
    private String jwtSecret;

    @Value("${app.jwt.issuer}")
    private String jwtIssuer;

    @Value("${app.jwt.expiration}")
    private int jwtExpiration;

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response,
                                Object handler, Exception ex) {
        // Skip token refresh for logout endpoints to avoid confusion
        String requestPath = request.getRequestURI();
        if (requestPath.contains("/authentication/logOut") ||
                requestPath.contains("/authentication/logout")) {
            return;
        }

        // Get the token from request attributes (set by JWTRequestFilter)
        JWToken jwToken = (JWToken) request.getAttribute(JWToken.JWT_ATTRIBUTE_NAME);

        // If we have a token and the response was successful, generate a fresh token
        if (jwToken != null && response.getStatus() == 200) {
            try {
                // Generate a fresh token with the same user information but updated expiration
                String freshToken = jwToken.encode(jwtIssuer, jwtSecret, jwtExpiration);

                // Add the fresh token to the response header for automatic token refresh
                response.setHeader(HttpHeaders.AUTHORIZATION, "Bearer " + freshToken);
            } catch (Exception e) {
                // Log error but don't fail the request
                System.err.println("Failed to generate fresh token: " + e.getMessage());
            }
        }
    }
}