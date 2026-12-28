package com.negotium.webmc.user.repository;

import com.negotium.webmc.user.model.User;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    @EntityGraph(attributePaths = "role")
    Optional<User> findByUsername(String username);

    @Modifying
    @Transactional
    @Query(
            value = """
                    UPDATE users
                    SET skin_url = :skinUrl, profile_theme = :profileTheme
                    WHERE id = :userId
                    """,
            nativeQuery = true
    )
    int updateProfile(
            @Param("userId") Long userId,
            @Param("skinUrl") String skinUrl,
            @Param("profileTheme") String profileTheme
    );

    @Modifying
    @Transactional
    @Query(
            value = """
                    UPDATE users u
                    SET role_id = r.id
                    FROM roles r
                    WHERE u.id = :userId
                      AND r.code = :roleCode
                    """,
            nativeQuery = true
    )
    int assignRole(@Param("userId") Long userId, @Param("roleCode") String roleCode);
}
