// DTO ответа при получении порции задач сервером/модом (GET /api/v1/servers/tasks).

package com.negotium.webmc.task.api.dto;

import java.util.List;

public record PollTasksResponse(
        List<TaskResponse> tasks
) {
}