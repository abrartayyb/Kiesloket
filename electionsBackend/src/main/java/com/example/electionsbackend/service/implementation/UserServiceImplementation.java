package com.example.electionsbackend.service.implementation;

import com.example.electionsbackend.model.User;
import com.example.electionsbackend.repository.UserRepository;
import com.example.electionsbackend.service.serviceInterface.UserServiceInterface;
import org.springframework.stereotype.Service;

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
    public String checkUserRole(String userName) {
        User user = (User) this.userRepository.getUsersByUserName(userName);
        return user.getUserType().toString();
    }
}
