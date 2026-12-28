package com.negotium.webmc.user.service;

import com.negotium.webmc.user.model.Role;
import com.negotium.webmc.user.repository.RoleRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.NoSuchElementException;

@Service
public class RoleService {

    private final RoleRepository roleRepository;

    public RoleService(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    @Transactional
    public Role createRole(String code, String name) {
        if (code == null || code.isBlank()) {
            throw new IllegalArgumentException("Field code must not be empty");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Field name must not be empty");
        }

        Role role = new Role();
        role.setCode(code.trim());
        role.setName(name.trim());
        return roleRepository.save(role);
    }

    @Transactional
    public Role updateRoleName(Long roleId, String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Field name must not be empty");
        }

        int updated = roleRepository.updateName(roleId, name.trim());
        if (updated == 0) {
            throw new NoSuchElementException("Role not found: " + roleId);
        }

        return roleRepository.findById(roleId)
                .orElseThrow(() -> new NoSuchElementException("Role not found: " + roleId));
    }
}
