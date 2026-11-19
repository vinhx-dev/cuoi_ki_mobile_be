package com.example.ecom.backend.service.user;

import com.example.ecom.backend.dto.user.request.UpdateProfileRequest;
import com.example.ecom.backend.dto.user.response.UserResponse;
import com.example.ecom.backend.dto.user.response.UserStatsResponse;

public interface UserService {
    UserResponse getProfile(Long userId);
    UserResponse updateProfile(Long userId, UpdateProfileRequest request);
    UserStatsResponse getStats(Long userId);
}
