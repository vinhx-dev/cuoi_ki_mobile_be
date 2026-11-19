package com.example.ecom.backend.service.admin.impl;

import com.example.ecom.backend.dto.admin.response.AdminUserDetailResponse;
import com.example.ecom.backend.dto.user.response.UserResponse;
import com.example.ecom.backend.entity.user.Role;
import com.example.ecom.backend.entity.user.User;
import com.example.ecom.backend.entity.user.UserStatus;
import com.example.ecom.backend.exception.ApiException;
import com.example.ecom.backend.repository.token.RefreshTokenRepository;
import com.example.ecom.backend.repository.user.UserRepository;
import com.example.ecom.backend.service.admin.AdminUserService;
import com.example.ecom.backend.service.user.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;
import java.util.Locale;

@Service
@RequiredArgsConstructor
public class AdminUserServiceImpl implements AdminUserService {

    private final UserRepository userRepository;
    private final RefreshTokenRepository refreshTokenRepository;
    private final UserService userService;

    @Override
    @Transactional(readOnly = true)
    public List<UserResponse> search(String keyword, UserStatus status) {
        String kw = keyword == null ? "" : keyword.trim().toLowerCase(Locale.ROOT);
        return userRepository.searchForAdmin(kw, status).stream().map(UserResponse::fromEntity).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public AdminUserDetailResponse getDetail(Long userId) {
        return new AdminUserDetailResponse(userService.getProfile(userId), userService.getStats(userId));
    }

    @Override
    @Transactional
    public UserResponse updateStatus(Long adminId, Long userId, UserStatus status) {
        if (status != UserStatus.ACTIVE && status != UserStatus.BLOCKED) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "Chỉ được chuyển sang ACTIVE hoặc BLOCKED");
        }
        if (userId.equals(adminId)) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "Không thể tự đổi trạng thái tài khoản của mình");
        }
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Không tìm thấy người dùng"));
        if (user.getRole() == Role.ROLE_ADMIN) {
            throw new ApiException(HttpStatus.FORBIDDEN, "Không thể khóa tài khoản admin khác");
        }
        user.setStatus(status);
        userRepository.saveAndFlush(user);
        if (status == UserStatus.BLOCKED) {
            // Thu hồi mọi refresh token; access token hiện tại hết hạn tối đa sau 1 giờ.
            refreshTokenRepository.revokeAllByUser(userId, Instant.now());
        }
        return UserResponse.fromEntity(user);
    }
}
