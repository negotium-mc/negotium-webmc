// DTO входящего запроса на создание задачи с фронтенда (POST /api/v1/client/tasks).

package com.negotium.mcplatform.task.api.dto;

import java.util.Map;

public record CreateTaskRequest(
        String type,
        Map<String, Object> payload
) {
}