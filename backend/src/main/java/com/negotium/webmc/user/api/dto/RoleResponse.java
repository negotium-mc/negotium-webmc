package com.negotium.webmc.user.api.dto;

import com.negotium.webmc.user.model.Role;

public record RoleResponse(
        Long id,
        String code,
        String name
) {
    public static RoleResponse fromEntity(Role role) {
        return new RoleResponse(role.getId(), role.getCode(), role.getName());
    }
}
