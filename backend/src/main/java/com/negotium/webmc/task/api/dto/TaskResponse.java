// DTO задачи в ответах API, соответствующий модели Task на фронтенде и в API-контракте.

package com.negotium.webmc.task.api.dto;

import com.negotium.webmc.task.model.Task;
import com.negotium.webmc.task.model.TaskStatus;

import java.time.Instant;
import java.util.Map;
import java.util.UUID;

public record TaskResponse(
        UUID id,
        String type,
        Map<String, Object> payload,
        TaskStatus status,
        String resultMessage,
        Instant createdAt
) {
    public static TaskResponse fromEntity(Task task) {
        return new TaskResponse(
                task.getId(),
                task.getType(),
                task.getPayload(),
                task.getStatus(),
                task.getResultMessage(),
                task.getCreatedAt()
        );
    }
}