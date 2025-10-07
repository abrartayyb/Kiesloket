package com.example.electionsbackend.controller;

import com.example.electionsbackend.dto.request.LogInRequestDto;
import com.example.electionsbackend.dto.response.LogInResponseDto;
import com.example.electionsbackend.service.serviceInterface.LogInServiceInterface;

import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class LogInController {
    private final LogInServiceInterface logInServiceInterface;

    public LogInController(LogInServiceInterface logInServiceInterface) {
        this.logInServiceInterface = logInServiceInterface;
    }

    /**
     * Login request handeling
     * <p>
     * First checks user inputs -- returns 400 with custom return message from logInResponseDto
     * If user input is 'correct' assigns a session -- returns 200 with JWT token
     * <p>
     * If anything goes wrong during this process return 500
     */
    @PostMapping("/logIn")
    public ResponseEntity<?> handleLogin(@RequestBody LogInRequestDto logInRequestDto) {
        try {
            LogInResponseDto response = logInServiceInterface.logInUser(logInRequestDto);

            if (response.isSuccess()) {
                return ResponseEntity.status(HttpStatusCode.valueOf(200)).body(response.getReturnMessage());
            } else {
                return ResponseEntity.status(HttpStatusCode.valueOf(400)).body(response.getReturnMessage());
            }
        } catch (Exception e) {
            LogInResponseDto response = logInServiceInterface.logInUser(logInRequestDto);
            response.setReturnMessage("Unexpected error.");
            return ResponseEntity.status(HttpStatusCode.valueOf(500)).body(response.getReturnMessage());
        }
    }
}
