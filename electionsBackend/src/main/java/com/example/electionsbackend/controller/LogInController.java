package com.example.electionsbackend.controller;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.electionsbackend.dto.request.LogInRequestDto;
import com.example.electionsbackend.dto.response.LogInResponseDto;
import com.example.electionsbackend.dto.response.LogOutResponseDto;
import com.example.electionsbackend.model.User;
import com.example.electionsbackend.repository.UserRepository;
import com.example.electionsbackend.service.serviceInterface.LogInServiceInterface;
import com.example.electionsbackend.service.serviceInterface.SessionServiceInterface;

@RestController
@RequestMapping("/authentication")
public class LogInController {
    private final LogInServiceInterface logInServiceInterface;
    private final SessionServiceInterface sessionServiceInterface;
    private final UserRepository userRepository;

    public LogInController(LogInServiceInterface logInServiceInterface, SessionServiceInterface sessionServiceInterface,
                           UserRepository userRepository) {
        this.logInServiceInterface = logInServiceInterface;
        this.sessionServiceInterface = sessionServiceInterface;
        this.userRepository = userRepository;
    }

    /**
     * Login request handling
     * <p>
     * First checks user inputs -- returns 400 with custom return message from
     * logInResponseDto
     * If user input is 'correct' assigns a session -- returns 200 with JWT token
     * <p>
     * If anything goes wrong during this process return 500
     */
    @PostMapping("/logIn")
    public ResponseEntity<LogInResponseDto> handleLogin(@RequestBody LogInRequestDto logInRequestDto) {
        try {
            LogInResponseDto response = logInServiceInterface.logInUser(logInRequestDto);
            if (response.isSuccess()) {
                String token;
                try {
                    User user = userRepository.getUserByEmail(logInRequestDto.getEmail());
                    token = sessionServiceInterface.createSession(user);
                } catch (Exception e) {
                    response.setReturnMessage("Unexpected error when creating session.");
                    response.setSuccess(false);
                    return ResponseEntity.status(HttpStatusCode.valueOf(500)).body(response);
                }
                return ResponseEntity.status(HttpStatusCode.valueOf(200))
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + token)
                        .body(response);
            } else {
                return ResponseEntity.status(HttpStatusCode.valueOf(400)).body(response);
            }
        } catch (Exception e) {
            LogInResponseDto response = new LogInResponseDto();
            response.setReturnMessage("Unexpected error.");
            response.setSuccess(false);
            return ResponseEntity.status(HttpStatusCode.valueOf(500)).body(response);
        }
    }

    /**
     * Logout request handling
     * <p>
     * Logout is handled client-side by dropping the token.
     * This endpoint provides a confirmation.
     * <p>
     * Returns 200 with success message.
     */
    @PostMapping("/logOut")
    public ResponseEntity<LogOutResponseDto> handleLogOut() {
        try {
            LogOutResponseDto response = new LogOutResponseDto();
            response.setSuccess(true);
            response.setReturnMessage("User logged out successfully.");
            return ResponseEntity.status(HttpStatusCode.valueOf(200)).body(response);
        } catch (Exception e) {
            LogOutResponseDto response = new LogOutResponseDto();
            response.setReturnMessage("Unexpected error occurred upon logout.");
            response.setSuccess(false);
            return ResponseEntity.status(HttpStatusCode.valueOf(500)).body(response);
        }
    }
}