package com.negotium.webmc.user.api.dto;

public record RegisterUserRequest(
        String username,
        String email,
        String password,
        String nickname
) {
}
