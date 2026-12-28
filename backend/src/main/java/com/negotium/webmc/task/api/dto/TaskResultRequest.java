// DTO запроса с результатом выполнения задачи от сервера/мода.

package com.negotium.webmc.task.api.dto;

import com.negotium.webmc.task.model.TaskStatus;

public record TaskResultRequest(
        TaskStatus status,
        String message
) {
}