package com.negotium.webmc.user.service;

import com.negotium.webmc.user.model.Role;
import com.negotium.webmc.user.model.User;
import com.negotium.webmc.user.repository.RoleRepository;
import com.negotium.webmc.user.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.NoSuchElementException;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;

    public UserService(UserRepository userRepository, RoleRepository roleRepository) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
    }

    @Transactional
    public User registerUser(String username, String email, String passwordHash, String nickname) {
        if (username == null || username.isBlank()) {
            throw new IllegalArgumentException("Field username must not be empty");
        }
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("Field email must not be empty");
        }
        if (passwordHash == null || passwordHash.isBlank()) {
            throw new IllegalArgumentException("Field passwordHash must not be empty");
        }
        if (nickname == null || nickname.isBlank()) {
            throw new IllegalArgumentException("Field nickname must not be empty");
        }

        Role playerRole = roleRepository.findByCode("player")
                .orElseThrow(() -> new IllegalStateException("Role 'player' not found"));

        User user = new User();
        user.setUsername(username.trim());
        user.setEmail(email.trim());
        user.setPasswordHash(passwordHash);
        user.setNickname(nickname.trim());
        user.setRole(playerRole);
        return userRepository.save(user);
    }

    @Transactional(readOnly = true)
    public User getProfile(String username) {
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new NoSuchElementException("User not found: " + username));
    }

    @Transactional
    public void updateProfile(Long userId, String skinUrl, String profileTheme) {
        int updated = userRepository.updateProfile(userId, skinUrl, profileTheme);
        if (updated == 0) {
            throw new NoSuchElementException("User not found: " + userId);
        }
    }

    @Transactional
    public void assignRole(Long userId, String roleCode) {
        if (roleCode == null || roleCode.isBlank()) {
            throw new IllegalArgumentException("Field roleCode must not be empty");
        }

        int updated = userRepository.assignRole(userId, roleCode.trim());
        if (updated == 0) {
            throw new NoSuchElementException("User or role not found");
        }
    }
}
