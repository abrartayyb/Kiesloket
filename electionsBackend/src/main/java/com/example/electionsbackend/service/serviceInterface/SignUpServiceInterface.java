package com.example.electionsbackend.service.serviceInterface;

import com.example.electionsbackend.dto.request.SignUpRequestDto;
import com.example.electionsbackend.dto.response.SignUpResponseDto;

/**
 * Service interface for handeling Signups.
 *
 * @author Britt Rood
 */

public interface SignUpServiceInterface {
    /**
     * Main sign up method - handles complete user registration process
     * Implementation should be transactional to ensure data consistency
     */
    SignUpResponseDto signUp(SignUpRequestDto signUpRequestDto);

    /**
     * Validates user input - can be called independently
     */
    boolean checkUserInput(SignUpRequestDto signUpRequestDto, SignUpResponseDto signUpResponseDto);

    /**
     * Creates user account - should be part of a transaction
     */
    boolean createUser(SignUpRequestDto signUpRequestDto, SignUpResponseDto signUpResponseDto);
}
