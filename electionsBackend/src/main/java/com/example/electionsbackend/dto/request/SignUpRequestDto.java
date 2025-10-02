package com.example.electionsbackend.dto.request;

import java.sql.Date;

/**
 * SignUpRequest data transfer object for the user
 * This is for communicating Frontend and Backend data.
 * <p>
 * -- The frontend should have a similar file in the DTO folder, which has been split in request and response DTOs.
 * -- NOTE: match the types!
 * <p>
 * Used to only provide the relevant data to a client, thus making the code more secure.
 */

public class SignUpRequestDto {
    private String email;
    private String username;
    private Date dateOfBirth;
    private String plainTextPassword;

    private String plainTextPasswordRepeat;

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPlainTextPassword() {
        return plainTextPassword;
    }

    public void setPlainTextPassword(String plainTextPassword) {
        this.plainTextPassword = plainTextPassword;
    }

    public String getPlainTextPasswordRepeat() {
        return plainTextPasswordRepeat;
    }

    public void setPlainTextPasswordRepeat(String plainTextPasswordRepeat) {
        this.plainTextPasswordRepeat = plainTextPasswordRepeat;
    }

    public java.sql.Date getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(Date dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }
}
