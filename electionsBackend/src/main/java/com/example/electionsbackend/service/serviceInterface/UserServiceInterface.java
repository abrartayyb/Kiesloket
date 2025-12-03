package com.example.electionsbackend.service.serviceInterface;

import com.example.electionsbackend.model.User;

public interface UserServiceInterface {
    String checkUserRole(String username);
    User getUserByUserName(String username);
}
