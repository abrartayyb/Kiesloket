package com.example.electionsbackend.service.implementation;

import com.example.electionsbackend.authentication.JWToken;
import com.example.electionsbackend.dto.request.UpdateProfileRequestDto;
import com.example.electionsbackend.dto.response.ProfileResponseDto;
import com.example.electionsbackend.model.User;
import com.example.electionsbackend.repository.UserRepository;
import com.example.electionsbackend.service.serviceInterface.ProfileServiceInterface;
import com.example.electionsbackend.service.validation.UserValidationService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Base64;

@Service
public class ProfileServiceImplementation implements ProfileServiceInterface {

    private final UserRepository userRepository;
    private final UserValidationService userValidationService;

    public ProfileServiceImplementation(UserRepository userRepository,  UserValidationService userValidationService) {
        this.userRepository = userRepository;
        this.userValidationService = userValidationService;
    }

    @Override
    public ProfileResponseDto getMyProfile(HttpServletRequest request) {
        try {
            // Get the decoded JWToken that the JWT filter placed in the request
            // using request.getAttribute allows the service to access the authenticated user.
            // This lets the service know which user is currently is logged-in
            JWToken token = (JWToken) request.getAttribute(JWToken.JWT_ATTRIBUTE_NAME);
            if (token == null) {
                return new ProfileResponseDto("No valid token found");
            }
            // get the username of the logged-in user form the jwt
            String username = token.getCallName();
            // The repository returns a list, but the username is unique so take the first match.
            // look up the username in the database using the username.
            User user = userRepository.getUsersByUsername(username).stream().findFirst().orElse(null);
            if (user == null) {
                return new ProfileResponseDto("User not found");
            }
            return new ProfileResponseDto(
                    user.getUsername(),
                    user.getEmail(),
                    user.getDateOfBirth(),
                    user.getUserType().toString()
            );


        } catch (Exception e) {
            return new ProfileResponseDto("server error");
        }
    }

    @Override
    public ProfileResponseDto updateMyProfile(HttpServletRequest request, UpdateProfileRequestDto dto) {

        // get the jwt token from the request
        // this token tells us which user is currently logged in.
        JWToken token = (JWToken) request.getAttribute(JWToken.JWT_ATTRIBUTE_NAME);
        if (token == null) {
            return new ProfileResponseDto("No valid token found");
        }
        // get the username of the current logged-in user
        String currentUsername = token.getCallName();

        // look up the user in the database using the username from the token
        User user = userRepository.getUsersByUsername(currentUsername)
                .stream()
                .findFirst()
                .orElse(null);
        if (user == null) {
            return new ProfileResponseDto("User not found");
        }

        // update the fields only if they are not empty

        // username can not be changed
        if(dto.getUsername() !=null && !dto.getUsername().isEmpty()){
                return new ProfileResponseDto("Gebruikersnaam kan niet woden aangepast");
        }

        // update email

        // check email format
        if(dto.getEmail() !=null && !dto.getEmail().isBlank()) {

            // if the email is the same, no checks needed
            if (!dto.getEmail().equals(user.getEmail())) {

                if (!userValidationService.checkEmailRegex(dto.getEmail())) {
                    return new ProfileResponseDto("ongeldig e-mailadres");
                }

                // check is email is already exists
                if (userValidationService.checkEmailExistence(dto.getEmail())) {
                    return new ProfileResponseDto("e-mailadres is al in gebruik");
                }
                user.setEmail(dto.getEmail());
            }
        }

        // update password
        if(dto.getPassword() !=null && !dto.getPassword().isBlank()){
            String passwordError = userValidationService.checkPassword(dto.getPassword());
            if(passwordError !=null){
                return new ProfileResponseDto(passwordError);
            }
            user.setPassword(hashPassword(dto.getPassword()));
        }

        // save all changes to the database
        userRepository.save(user);

        // return the updated profile information.
        return new ProfileResponseDto(
                user.getUsername(),
                user.getEmail(),
                user.getDateOfBirth(),
                user.getUserType().toString()
        );


    }

    /*
    * ref: https://www.baeldung.com/sha-256-hashing-java
    * */
    // This method turns a normal password into a secure hashed version
    private String hashPassword(String password) {
        try {
            // MessageDigest is a built-in java tool used to create hashes, like sha 256
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
           // a byte is a list of small numbers that represent data
            // here we convert the password text into (numbers)bytes and hash them
            byte[] hashedPassword = messageDigest.digest(password.getBytes(StandardCharsets.UTF_8));
           // Base64 turns the byte[] (raw data) into a readable string so we can store it in the database
            // getEncoder gives us the tool to do that.
            return Base64.getEncoder().encodeToString(hashedPassword);
        } catch (Exception e) {
            throw new RuntimeException("Error hashing password",e);
        }
    }




}
