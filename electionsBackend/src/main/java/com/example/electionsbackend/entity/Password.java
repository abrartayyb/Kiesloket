package com.example.electionsbackend.entity;

import jakarta.persistence.*;

import java.sql.Date;

@Entity
@Table(name = "password")
public class Password {
    // FK userID
    @Id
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

    @Column(name = "expires_at", nullable = false)
    private Date expiresAt;

    public Password() {
    }

    public Password(String userEmail, String password, Date expiresAt) {
        this.userEmail = userEmail;
        this.password = password;
        this.expiresAt = expiresAt;
    }

    public String getUserEmail() {
        return userEmail;
    }

    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Date getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(Date expiresAt) {
        this.expiresAt = expiresAt;
    }
}
