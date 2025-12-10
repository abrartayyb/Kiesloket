package com.example.electionsbackend.service.serviceInterface;

import com.example.electionsbackend.dto.request.UpdateProfileRequestDto;
import com.example.electionsbackend.dto.response.ProfileResponseDto;
import jakarta.servlet.http.HttpServletRequest;
/**
 * The HttpServletRequest is required because the JWTRequestFilter places
 * the decoded JWToken into the request attributes.
 *
 * By using the request, the service can extract the current user's token,
 * retrieve the username from it, and load the correct profile information.
 *
 * Without the HttpServletRequest, this service would have no access to
 * the authenticated user's identity.
 */

public interface ProfileServiceInterface {
   ProfileResponseDto getMyProfile(HttpServletRequest request);
   ProfileResponseDto updateMyProfile(HttpServletRequest request, UpdateProfileRequestDto dto);
}
