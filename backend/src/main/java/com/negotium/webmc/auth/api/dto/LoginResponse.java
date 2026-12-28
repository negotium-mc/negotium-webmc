package com.negotium.webmc.auth.api.dto;

public record LoginResponse(
        String accessToken,
        String tokenType,
        long expiresInSeconds,
        Long userId,
        String username,
        String role
) {
}
