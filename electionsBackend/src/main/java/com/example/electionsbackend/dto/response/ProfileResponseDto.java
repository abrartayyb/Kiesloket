package com.example.electionsbackend.dto.response;

import java.sql.Date;

public class ProfileResponseDto {
    private String username;
    private String email;
    private Date dateOfBirth;
    private String role;
   private boolean success;
   private String returnMessage;

    public ProfileResponseDto(String username, String email, Date dateOfBirth, String role) {
        this.username = username;
        this.email = email;
        this.dateOfBirth = dateOfBirth;
        this.role = role;
        this.success = true;
        this.returnMessage = "profielgegevens succesvol opgeslagen!";


    }

    public ProfileResponseDto(String returnMessage) {
        this.success = false;
        this.returnMessage = returnMessage;

    }



    public String getUsername() {
        return username;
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

    public String getReturnMessage() {
        return returnMessage;
    }
    public boolean isSuccess() {
        return success;
    }
}
