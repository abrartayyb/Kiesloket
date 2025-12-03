package com.example.electionsbackend.service.implementation;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.electionsbackend.model.User;
import com.example.electionsbackend.repository.UserRepository;
import com.example.electionsbackend.service.serviceInterface.UserServiceInterface;

/**
 * User service for user related queries
 */
@Service
public class UserServiceImplementation implements UserServiceInterface {
    private final UserRepository userRepository;

    public UserServiceImplementation(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public String checkUserRole(String username) {
        List<User> users = this.userRepository.getUsersByUsername(username);
        if (users.isEmpty()) {
            return "user";  // Default to regular user if not found
        }
        return users.get(0).getUserType().toString();
    }

    @Override
    public User getUserByUserName(String username) {
        List<User> users = this.userRepository.getUsersByUsername(username);
        if (users.isEmpty()) {
            return null;
        }
        return users.get(0);
    }

}
