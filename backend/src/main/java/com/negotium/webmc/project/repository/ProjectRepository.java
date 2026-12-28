package com.negotium.webmc.project.repository;

import com.negotium.webmc.project.model.Project;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

public interface ProjectRepository extends JpaRepository<Project, Long> {

    @Modifying
    @Transactional
    @Query(
            value = """
                    UPDATE projects
                    SET status = :status,
                        completed_at = CASE
                            WHEN :status = 'completed' THEN COALESCE(completed_at, now())
                            ELSE NULL
                        END
                    WHERE id = :projectId
                    """,
            nativeQuery = true
    )
    int updateStatus(@Param("projectId") Long projectId, @Param("status") String status);
}
