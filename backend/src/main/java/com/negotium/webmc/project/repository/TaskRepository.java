package com.negotium.webmc.project.repository;

import com.negotium.webmc.project.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {

    @Modifying
    @Transactional
    @Query(
            value = """
                    UPDATE tasks
                    SET assigned_user_id = :userId
                    WHERE id = :taskId
                    """,
            nativeQuery = true
    )
    int assignUser(@Param("taskId") Long taskId, @Param("userId") Long userId);

    @Modifying
    @Transactional
    @Query(
            value = """
                    UPDATE tasks
                    SET status = :status
                    WHERE id = :taskId
                    """,
            nativeQuery = true
    )
    int updateStatus(@Param("taskId") Long taskId, @Param("status") String status);

    @Query(
            value = """
                    SELECT u.nickname AS "player",
                           COUNT(*) AS "doneTasks"
                    FROM tasks t
                    JOIN users u ON u.id = t.assigned_user_id
                    WHERE t.status = 'done'
                    GROUP BY u.id, u.nickname
                    ORDER BY COUNT(*) DESC, u.id
                    LIMIT :topN
                    """,
            nativeQuery = true
    )
    List<PlayerDoneTasksProjection> findTopPlayersByDoneTasks(@Param("topN") int topN);
}
