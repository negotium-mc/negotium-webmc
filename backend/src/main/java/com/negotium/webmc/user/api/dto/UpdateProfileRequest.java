package com.negotium.webmc.user.api.dto;

public record UpdateProfileRequest(
        String skinUrl,
        String profileTheme
) {
}
