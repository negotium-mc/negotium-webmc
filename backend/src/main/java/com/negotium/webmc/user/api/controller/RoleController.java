package com.negotium.webmc.user.api.controller;

import com.negotium.webmc.user.api.dto.CreateRoleRequest;
import com.negotium.webmc.user.api.dto.RoleResponse;
import com.negotium.webmc.user.api.dto.UpdateRoleRequest;
import com.negotium.webmc.user.service.RoleService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/roles")
public class RoleController {

    private final RoleService roleService;

    public RoleController(RoleService roleService) {
        this.roleService = roleService;
    }

    @PostMapping
    public ResponseEntity<RoleResponse> createRole(@RequestBody CreateRoleRequest request) {
        var role = roleService.createRole(request.code(), request.name());
        return ResponseEntity.status(HttpStatus.CREATED).body(RoleResponse.fromEntity(role));
    }

    @PutMapping("/{roleId}")
    public RoleResponse updateRole(
            @PathVariable("roleId") Long roleId,
            @RequestBody UpdateRoleRequest request
    ) {
        return RoleResponse.fromEntity(roleService.updateRoleName(roleId, request.name()));
    }
}
