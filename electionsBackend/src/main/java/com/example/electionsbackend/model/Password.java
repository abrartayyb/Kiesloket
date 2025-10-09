package com.example.electionsbackend.model;

import jakarta.persistence.*;

import java.sql.Date;

@Entity
@Table(name = "password")
public class Password {
    // FK userID
    @Id
    @Column(name = "user_email", nullable = false, unique = true)
    private String userEmail;

    @Column(name = "username", nullable = false, unique = true)
    private String userName;

    // Hashed password string
    @Column(name = "password", nullable = false, unique = false)
    private String password;

    @Column(name = "expires_at", nullable = false)
    private Date expiresAt;

    public Password() {
    }

    public Password(String userEmail, String userName, String password, Date expiresAt) {
        this.userEmail = userEmail;
        this.userName = userName;
        this.password = password;
        this.expiresAt = expiresAt;
    }

    public String getUserEmail() {
        return userEmail;
    }

    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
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
