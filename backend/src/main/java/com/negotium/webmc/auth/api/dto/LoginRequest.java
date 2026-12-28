package com.negotium.webmc.auth.api.dto;

public record LoginRequest(
        String username,
        String password
) {
}
