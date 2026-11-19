package com.example.ecom.backend.dto.user.response;

import com.example.ecom.backend.entity.user.Role;
import com.example.ecom.backend.entity.user.User;
import com.example.ecom.backend.entity.user.UserStatus;

import java.time.LocalDateTime;

public record UserResponse(
        Long id,
        String email,
        String fullName,
        String phone,
        String address,
        Role role,
        UserStatus status,
        LocalDateTime createdAt
) {
    public static UserResponse fromEntity(User user) {
        if (user == null) {
            return null;
        }
        return new UserResponse(
                user.getId(),
                user.getEmail(),
                user.getFullName(),
                user.getPhone(),
                user.getAddress(),
                user.getRole(),
                user.getStatus(),
                user.getCreatedAt()
        );
    }
}
