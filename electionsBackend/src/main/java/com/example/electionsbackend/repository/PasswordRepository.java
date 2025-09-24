package com.example.electionsbackend.repository;

import com.example.electionsbackend.entity.Password;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;

@Repository
public interface PasswordRepository extends JpaRepository<Password, String>  {
}
