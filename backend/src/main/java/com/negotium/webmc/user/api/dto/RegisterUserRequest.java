package com.negotium.webmc.user.api.dto;

public record RegisterUserRequest(
        String username,
        String email,
        String passwordHash,
        String nickname
) {
}
