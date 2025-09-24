package com.example.electionsbackend.dto.request;

import java.util.Date;

/**
 * SignUpRequest data transfer object for the user
 * This is for communicating Frontend and Backend data.
 * <p>
 * -- The frontend should have a similar file in the DTO folder, which has been split in request and response DTOs.
 * -- NOTE: match the types!
 * <p>
 * Used to only provide the relevant data to a client, thus making the code more secure.
 */

public class SignUpRequest {
    private String email;
    private Date dateOfBirth;
    private String plainTextPassword;

    // Constructor to initialize the SignUpRequest
    public SignUpRequest() {
        this.email = email;
        this.dateOfBirth = dateOfBirth;
        this.plainTextPassword = plainTextPassword;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPlainTextPassword() {
        return plainTextPassword;
    }

    public void setPlainTextPassword(String plainTextPassword) {
        this.plainTextPassword = plainTextPassword;
    }

    public Date getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(Date dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }
}
