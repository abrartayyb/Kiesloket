package com.example.electionsbackend.repository;

import com.example.electionsbackend.model.Password;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

// NOTE TO SELF: NO SQL, just hibernate
@Repository
public interface PasswordRepository extends CrudRepository<Password, String> {
    /**
     * For future login implementation --
     * Fetch password using email to check against filled out password
     */

    /**
     * For future login implementation --
     * Fetch password using username to check against filled out password
     */
}
