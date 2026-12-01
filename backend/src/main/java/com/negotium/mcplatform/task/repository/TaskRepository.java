// Репозиторий доступа к таблице tasks в PostgreSQL: предоставляет стандартные CRUD-методы
// и безопасную выборку PENDING-задач с блокировкой строк для очереди.

package com.negotium.mcplatform.task.repository;

import com.negotium.mcplatform.task.model.Task;
import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface TaskRepository extends JpaRepository<Task, UUID> {

    List<Task> findAllByOrderByCreatedAtDesc();

    @Query(
            value = """
                    SELECT *
                    FROM tasks
                    WHERE status = 'PENDING'
                    ORDER BY created_at ASC
                    LIMIT :limit
                    FOR UPDATE SKIP LOCKED
                    """,
            nativeQuery = true
    )
    List<Task> lockNextPendingTasks(@Param("limit") int limit);
}