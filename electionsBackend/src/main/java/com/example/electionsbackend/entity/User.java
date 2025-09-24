package com.example.electionsbackend.entity;

import jakarta.persistence.*;

import java.util.Date;

@Entity(name = "user")
public class User {
    @Id
    @Column(name = "email", nullable = false, unique = true)
    private String email;

    @Column(name = "date_of_birth", nullable = false)
    private Date dateOfBirth;

    @Column(name = "user_name", nullable = false, unique = true, length = 16)
    private String userName;

    @Enumerated(EnumType.STRING)
    @Column(name = "user_type", nullable = false)
    private UserType userType;
}