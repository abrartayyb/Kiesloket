package com.example.electionsbackend.authentication;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JWTRequestFilter extends OncePerRequestFilter {

    @Value("${app.jwt.secret}")
    private String jwtSecret;

    @Value("${app.jwt.issuer}")
    private String jwtIssuer;

    @Override
    public void doFilterInternal(HttpServletRequest request, HttpServletResponse response,
            FilterChain chain) throws IOException, ServletException {
        // Skip JWT validation for preflight requests
        if (request.getMethod().equals("OPTIONS")) {
            chain.doFilter(request, response);
            return;
        }
        // Exception for JWT validation for the authentication endpoints (login, signup, logout)
        String requestPath = request.getRequestURI();
        if (requestPath.contains("/authentication/logIn")
                || requestPath.contains("/authentication/signUp")
                || requestPath.contains("/authentication/logout")
                || requestPath.contains("/api/GetAllPost")
                || (requestPath.contains("/api/comments") && request.getMethod().equals("GET"))
                || requestPath.startsWith("/actuator")
                || requestPath.equals("/")
                || requestPath.startsWith("/favicon")
                || requestPath.contains("/api/showPostPage")
                || requestPath.contains("/v3/api-docs")
                || requestPath.contains("/swagger-ui")
                || requestPath.contains("/api/partyResults")
                || requestPath.contains("/api/candidateResults")
                || requestPath.contains("/api/availableElections")
                || requestPath.contains("/api/constituencies")
                || requestPath.contains("/api/municipalities")
                || requestPath.contains("/api/pollingStations")) {
            chain.doFilter(request, response);
            return;
        }

        // get token string from request header
        String encryptedToken = request.getHeader(HttpHeaders.AUTHORIZATION);
        // block the request if no token is found -- return status 401
        if (encryptedToken == null || !encryptedToken.startsWith("Bearer ")) {
            response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "No valid token provided.");
            return;
        }
        try {
            // decode token - removing 'Bearer' first
            JWToken jwToken = JWToken.decode(encryptedToken.replace("Bearer ", ""), jwtIssuer, jwtSecret);
            // Set token info as an attribute for the request
            request.setAttribute(JWToken.JWT_ATTRIBUTE_NAME, jwToken);
            // Apply remaining filter steps towards the REST controller
            chain.doFilter(request, response);
        } catch (RuntimeException e) {
            response.sendError(HttpServletResponse.SC_UNAUTHORIZED,
                    e.getMessage() + " You need to log in first.");
        }
    }
}
