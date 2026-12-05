// Сервис очереди задач: создаёт новые задачи со статусом PENDING, выдаёт порцию задач
// серверу с переводом в IN_PROGRESS и сохраняет результат выполнения.

package com.negotium.mcplatform.task.service;

import com.negotium.mcplatform.task.model.Task;
import com.negotium.mcplatform.task.model.TaskStatus;
import com.negotium.mcplatform.task.repository.TaskRepository;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.UUID;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class TaskQueueService {

    private final TaskRepository taskRepository;

    public TaskQueueService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    @Transactional
    public Task createTask(String type, Map<String, Object> payload) {
        if (type == null || type.isBlank()) {
            throw new IllegalArgumentException("\n" + "Field type must not be empty");
        }
        if (payload == null || payload.isEmpty()) {
            throw new IllegalArgumentException("Field payload must not be empty");
        }

        Task task = new Task();
        task.setType(type.trim());
        task.setPayload(payload);
        task.setStatus(TaskStatus.PENDING);
        task.setResultMessage(null);
        task.setCreatedAt(Instant.now());

        return taskRepository.save(task);
    }

    @Transactional(readOnly = true)
    public List<Task> getAllTasks() {
        return taskRepository.findAllByOrderByCreatedAtDesc();
    }

    @Transactional
    public List<Task> pollPendingTasks(int limit) {
        int safeLimit = Math.max(1, Math.min(limit, 50));
        List<Task> tasks = taskRepository.lockNextPendingTasks(safeLimit);
        Instant now = Instant.now();

        for (Task task : tasks) {
            task.setStatus(TaskStatus.IN_PROGRESS);
            task.setStartedAt(now);
        }

        return tasks;
    }

    @Transactional
    public Task submitResult(UUID taskId, TaskStatus status, String message) {
        if (status != TaskStatus.COMPLETED && status != TaskStatus.FAILED) {
            throw new IllegalArgumentException("Final status must be COMPLETED or FAILED");
        }

        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new NoSuchElementException("Task not found: " + taskId));

        task.setStatus(status);
        task.setResultMessage(message);
        task.setFinishedAt(Instant.now());

        return taskRepository.save(task);
    }
}