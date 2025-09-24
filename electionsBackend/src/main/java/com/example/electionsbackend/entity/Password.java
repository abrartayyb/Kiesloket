package com.example.electionsbackend.entity;

import jakarta.persistence.*;

import java.util.Date;

@Entity(name = "password")
public class Password {
    // Separate primary key
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "password_id")
    private Long passwordId;

    // FK userID
    @Column(name = "user_email", nullable = false, unique = true)
    private String userEmail;

    // Relationship mapping - one password per user. Password should be updated when changed / reset.
    @OneToOne
    @JoinColumn(name = "user_email",
            referencedColumnName = "email",
            foreignKey = @ForeignKey(name = "FK_PASSWORD_USER"))
    private User user;

    // Hashed password string, includes salt
    @Column(name = "password", nullable = false, unique = false)
    private String password;

    @Column(name = "expiresAt", nullable = false)
    private Date expiresAt;
}
