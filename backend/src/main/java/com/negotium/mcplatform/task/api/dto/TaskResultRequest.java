// DTO запроса с результатом выполнения задачи от сервера/мода.

package com.negotium.mcplatform.task.api.dto;

import com.negotium.mcplatform.task.model.TaskStatus;

public record TaskResultRequest(
        TaskStatus status,
        String message
) {
}