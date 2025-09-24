package com.example.electionsbackend.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SignUpController {
    /**
     * Sign up function for user --
     * Handles Sign up, sends through to server where the information is checked.
     * If all provided information is deemed okay:
     * - Statuscode 200
     * - an account is created
     * - a session token is returned.
     * - User is redirected to the 'homepage'
     *
     * If (part of) the provided information is considered incorrect:
     * - statuscode 400
     * - a request to update the field of information will be returned.
     */
}
