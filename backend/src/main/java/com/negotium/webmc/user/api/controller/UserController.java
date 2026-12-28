package com.negotium.webmc.user.api.controller;

import com.negotium.webmc.security.JwtClaims;
import com.negotium.webmc.user.api.dto.AssignRoleRequest;
import com.negotium.webmc.user.api.dto.RegisterUserRequest;
import com.negotium.webmc.user.api.dto.UpdateProfileRequest;
import com.negotium.webmc.user.api.dto.UserProfileResponse;
import com.negotium.webmc.user.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<UserProfileResponse> register(@RequestBody RegisterUserRequest request) {
        var user = userService.registerUser(
                request.username(),
                request.email(),
                request.password(),
                request.nickname()
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(UserProfileResponse.fromEntity(user));
    }

    @GetMapping("/{username}")
    public UserProfileResponse getProfile(
            @PathVariable("username") String username,
            @AuthenticationPrincipal Jwt jwt
    ) {
        if (!JwtClaims.isAdmin(jwt) && !username.equals(JwtClaims.username(jwt))) {
            throw new AccessDeniedException("Access denied");
        }
        return UserProfileResponse.fromEntity(userService.getProfile(username));
    }

    @PutMapping("/{userId}/profile")
    public ResponseEntity<Void> updateProfile(
            @PathVariable("userId") Long userId,
            @RequestBody UpdateProfileRequest request,
            @AuthenticationPrincipal Jwt jwt
    ) {
        if (!JwtClaims.isAdmin(jwt) && !userId.equals(JwtClaims.userId(jwt))) {
            throw new AccessDeniedException("Access denied");
        }
        userService.updateProfile(userId, request.skinUrl(), request.profileTheme());
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{userId}/role")
    public ResponseEntity<Void> assignRole(
            @PathVariable("userId") Long userId,
            @RequestBody AssignRoleRequest request
    ) {
        userService.assignRole(userId, request.roleCode());
        return ResponseEntity.noContent().build();
    }
}
