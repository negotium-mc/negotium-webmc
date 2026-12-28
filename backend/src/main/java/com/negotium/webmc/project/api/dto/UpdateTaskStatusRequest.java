package com.negotium.webmc.project.api.dto;

import com.negotium.webmc.project.model.TaskStatus;

public record UpdateTaskStatusRequest(
        TaskStatus status
) {
}
