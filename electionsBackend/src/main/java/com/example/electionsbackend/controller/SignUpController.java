package com.example.electionsbackend.controller;

import com.example.electionsbackend.dto.request.SignUpRequestDto;
import com.example.electionsbackend.dto.response.SignUpResponseDto;
import com.example.electionsbackend.model.User;
import com.example.electionsbackend.repository.UserRepository;
import com.example.electionsbackend.service.serviceInterface.SignUpServiceInterface;
import com.example.electionsbackend.service.serviceInterface.SessionServiceInterface;
import org.springframework.http.HttpHeaders;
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
    private SessionServiceInterface sessionServiceInterface;
    private UserRepository userRepository;


    public SignUpController(SignUpServiceInterface signUpServiceInterface, SessionServiceInterface sessionServiceInterface, UserRepository userRepository) {
        this.signUpServiceInterface = signUpServiceInterface;
        this.sessionServiceInterface = sessionServiceInterface;
        this.userRepository = userRepository;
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
                String token;
                try {
                    User user = userRepository.getUserByEmail(signUpRequestDto.getEmail());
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
            SignUpResponseDto response = signUpServiceInterface.signUp(signUpRequestDto);
            response.setReturnMessage("Unexpected error.");
            return ResponseEntity.status(HttpStatusCode.valueOf(500)).body(response.getReturnMessage());
        }
    }
}
