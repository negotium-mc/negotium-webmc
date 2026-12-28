package com.negotium.webmc.action.repository;

import com.negotium.webmc.action.model.Action;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface ActionRepository extends JpaRepository<Action, Long>, ActionRepositoryCustom {

    List<Action> findAllByOrderByCreatedAtDesc();

    @Modifying
    @Transactional
    @Query(
            value = """
                    UPDATE actions
                    SET status = :status,
                        result = CAST(:result AS jsonb),
                        completed_at = now()
                    WHERE id = :actionId
                      AND status = 'in_progress'
                    """,
            nativeQuery = true
    )
    int completeAction(
            @Param("actionId") Long actionId,
            @Param("status") String status,
            @Param("result") String result
    );

    @Modifying
    @Transactional
    @Query(
            value = """
                    UPDATE actions
                    SET status = 'pending', result = NULL
                    WHERE status = 'in_progress'
                      AND created_at < now() - INTERVAL '10 minutes'
                    """,
            nativeQuery = true
    )
    int resetStaleInProgressActions();
}
