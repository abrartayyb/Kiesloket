package com.example.electionsbackend.controller;

import com.example.electionsbackend.dto.response.ProfileResponseDto;
import com.example.electionsbackend.service.serviceInterface.ProfileServiceInterface;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/profile")
public class ProfileController {

    private final ProfileServiceInterface  profileInterface;

    public ProfileController(ProfileServiceInterface profileInterface) {
        this.profileInterface = profileInterface;
    }

    @GetMapping("/me")
    public ProfileResponseDto getMyProfile(HttpServletRequest request) {
        return profileInterface.getMyProfile(request);
    }
}
