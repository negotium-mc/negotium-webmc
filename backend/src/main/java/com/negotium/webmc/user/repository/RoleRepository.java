package com.negotium.webmc.user.repository;

import com.negotium.webmc.user.model.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Long> {

    Optional<Role> findByCode(String code);

    @Modifying
    @Transactional
    @Query("UPDATE Role r SET r.name = :name WHERE r.id = :roleId")
    int updateName(@Param("roleId") Long roleId, @Param("name") String name);
}
