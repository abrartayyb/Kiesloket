package com.example.electionsbackend.service.implementation;

import com.example.electionsbackend.authentication.JWToken;
import com.example.electionsbackend.dto.request.UpdateProfileRequestDto;
import com.example.electionsbackend.dto.response.ProfileResponseDto;
import com.example.electionsbackend.model.User;
import com.example.electionsbackend.repository.UserRepository;
import com.example.electionsbackend.service.serviceInterface.ProfileServiceInterface;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Service;

@Service
public class ProfileServiceImplementation implements ProfileServiceInterface {

    private final UserRepository userRepository;

    public ProfileServiceImplementation(UserRepository userRepository) {
        this.userRepository = userRepository;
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

        // update username
        if(dto.getUsername() !=null && !dto.getUsername().isBlank()){
            if(!userRepository.getUsersByUsername(dto.getUsername()).isEmpty()) {
                return new ProfileResponseDto("Username already exists");
            }
            user.setUsername(dto.getUsername());
        }

        // update email, if provided
        if(dto.getEmail() !=null && !dto.getEmail().isBlank()){
            if(!userRepository.getUsersByEmail(dto.getEmail()).isEmpty()){
                return new ProfileResponseDto("Email already exists");
            }
            user.setEmail(dto.getEmail());
        }

        return null;
    }

}
