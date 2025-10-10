package com.example.electionsbackend.service.serviceInterface;

import com.example.electionsbackend.dto.request.LogInRequestDto;
import com.example.electionsbackend.dto.response.LogInResponseDto;

public interface LogInServiceInterface {
    LogInResponseDto logInUser(LogInRequestDto logInRequestDto);
}
