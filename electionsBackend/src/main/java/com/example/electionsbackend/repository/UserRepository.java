package com.example.electionsbackend.repository;

import com.example.electionsbackend.entity.User;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

@Repository
public interface UserRepository extends CrudRepository<User, String> {
    /**
     * Create new User
     */

    /**
     * Check if email already exists
     */
    List<User> getUsersByEmail(String email);

    /**
     * Check if username already exists
     */
    List<User> getUsersByUserName(String username);
}
