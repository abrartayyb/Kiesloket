package com.example.electionsbackend.repository;

import com.example.electionsbackend.model.User;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepository extends CrudRepository<User, String> {
    /**
     * Check if email already exists
     */
    List<User> getUsersByEmail(String email);

    /**
     * Check if username already exists
     */
    List<User> getUsersByUsername(String username);

    /**
     * Get User by email, for getting userRole and username
     */
    User getUserByEmail(String Email);

    User findByUsername(String username);
}