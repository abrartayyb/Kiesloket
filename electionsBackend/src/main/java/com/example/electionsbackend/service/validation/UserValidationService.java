package com.example.electionsbackend.service.validation;

import com.example.electionsbackend.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserValidationService {

    private final UserRepository userRepository;

    public UserValidationService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    /**
     * Check if
     * - email contains standard email components
     * - email exists in database already
     */
    public boolean checkEmailRegex(String email) {
        return email.matches("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$");
    }

    public boolean checkEmailExistence(String email) {
        return !userRepository.getUsersByEmail(email).isEmpty();
    }

    /**
     * Check if username exists in database already
     */
    public boolean checkUsernameExistence(String username) {
        return !userRepository.getUsersByUsername(username).isEmpty();
    }

}
