package com.negotium.webmc.user.api.dto;

import com.negotium.webmc.user.model.User;

import java.time.Instant;

public record UserProfileResponse(
        Long id,
        String username,
        String email,
        String nickname,
        String skinUrl,
        String profileTheme,
        String role,
        Instant createdAt,
        Instant lastLoginAt
) {
    public static UserProfileResponse fromEntity(User user) {
        return new UserProfileResponse(
                user.getId(),
                user.getUsername(),
                user.getEmail(),
                user.getNickname(),
                user.getSkinUrl(),
                user.getProfileTheme(),
                user.getRole().getName(),
                user.getCreatedAt(),
                user.getLastLoginAt()
        );
    }
}
