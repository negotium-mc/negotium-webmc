// DTO ответа после сохранения результата выполнения задачи.

package com.negotium.webmc.task.api.dto;

import com.negotium.webmc.task.model.Task;
import com.negotium.webmc.task.model.TaskStatus;

import java.util.UUID;

public record TaskResultResponse(
        UUID id,
        TaskStatus status,
        String resultMessage
) {
    public static TaskResultResponse fromEntity(Task task) {
        return new TaskResultResponse(
                task.getId(),
                task.getStatus(),
                task.getResultMessage()
        );
    }
}