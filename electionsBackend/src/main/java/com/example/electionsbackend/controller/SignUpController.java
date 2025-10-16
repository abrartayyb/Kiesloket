package com.example.electionsbackend.controller;

import com.example.electionsbackend.dto.request.LogInRequestDto;
import com.example.electionsbackend.dto.request.SignUpRequestDto;
import com.example.electionsbackend.dto.response.SignUpResponseDto;
import com.example.electionsbackend.service.serviceInterface.SignUpServiceInterface;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/authentication")
public class SignUpController {
    private final SignUpServiceInterface signUpServiceInterface;
    private LogInController logInController;
    private LogInRequestDto logInRequestDto;

    public SignUpController(SignUpServiceInterface signUpServiceInterface) {
        this.signUpServiceInterface = signUpServiceInterface;
    }

    /**
     * Sign up function for user --
     * Handles Sign up, sends through to server where the information is checked.
     * If all provided information is deemed okay:
     * - Statuscode 200
     * - an account is created
     * - a session token is returned.
     * - User is redirected to the 'homepage'
     * <p>
     * If (part of) the provided information is considered incorrect:
     * - statuscode 400
     * - a request to update the field of information will be returned.
     * <p>
     * 500 if something goes wrong due to server issues.
     */
    @PostMapping("/signUp")
    public ResponseEntity<?> signUp(@RequestBody SignUpRequestDto signUpRequestDto) {
        try {
            SignUpResponseDto response = signUpServiceInterface.signUp(signUpRequestDto);

            if (response.isSuccess()) {
                logInRequestDto.setEmail(signUpRequestDto.getEmail());
                logInRequestDto.setPassword(signUpRequestDto.getPlainTextPassword());
                return logInController.handleLogin(logInRequestDto);
            } else {
                return ResponseEntity.status(HttpStatusCode.valueOf(400)).body(response.getReturnMessage());
            }
        } catch (Exception e) {
            SignUpResponseDto response = signUpServiceInterface.signUp(signUpRequestDto);
            response.setReturnMessage("Unexpected error.");
            return ResponseEntity.status(HttpStatusCode.valueOf(500)).body(response.getReturnMessage());
        }
    }
}
