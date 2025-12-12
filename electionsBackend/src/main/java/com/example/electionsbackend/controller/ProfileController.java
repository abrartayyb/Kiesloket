package com.example.electionsbackend.controller;
import com.example.electionsbackend.dto.request.UpdateProfileRequestDto;
import com.example.electionsbackend.dto.response.ProfileResponseDto;
import com.example.electionsbackend.service.serviceInterface.ProfileServiceInterface;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/profile")
public class ProfileController {

    private static final Logger log = LoggerFactory.getLogger(ProfileController.class);
    private final ProfileServiceInterface  profileInterface;


    public ProfileController(ProfileServiceInterface profileInterface) {
        this.profileInterface = profileInterface;
    }

    @GetMapping
    public ResponseEntity<ProfileResponseDto> getMyProfile(HttpServletRequest request) {
        try{
            log.info("Profile endpoint called");
            ProfileResponseDto response = profileInterface.getMyProfile(request);
             return ResponseEntity.ok(response);

        } catch (Exception e){
            log.error("getMyProfile exception", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }

    }

    @PutMapping("/update")
    public ResponseEntity<ProfileResponseDto> updateMyProfile(HttpServletRequest request, @RequestBody UpdateProfileRequestDto dto) {
        try{
            log.info("Profile endpoint called");
            ProfileResponseDto response = profileInterface.updateMyProfile(request, dto);
            return ResponseEntity.ok(response);
        } catch (Exception e){
            log.error("updateMyProfile exception", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}
