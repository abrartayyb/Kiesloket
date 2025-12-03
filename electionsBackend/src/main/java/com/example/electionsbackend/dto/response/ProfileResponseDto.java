package com.example.electionsbackend.dto.response;

import java.sql.Date;

public class ProfileResponseDto {
    private String userName;
    private String email;
    private Date dateOfBirth;
    private String role;

    public ProfileResponseDto(String userName, String email, Date dateOfBirth, String role) {
        this.userName = userName;
        this.email = email;
        this.dateOfBirth = dateOfBirth;
        this.role = role;
    }

    public String getUserName() {
        return userName;
    }

    public String getEmail() {
        return email;
    }

    public Date getDateOfBirth() {
        return dateOfBirth;
    }

    public String getRole() {
        return role;
    }
}
