package com.negotium.webmc.project.api.dto;

import com.negotium.webmc.project.model.Task;
import com.negotium.webmc.project.model.TaskStatus;

public record TaskResponse(
        Long id,
        Long projectId,
        String description,
        TaskStatus status,
        Long assignedUserId
) {
    public static TaskResponse fromEntity(Task task) {
        return new TaskResponse(
                task.getId(),
                task.getProject().getId(),
                task.getDescription(),
                task.getStatus(),
                task.getAssignedUser() == null ? null : task.getAssignedUser().getId()
        );
    }
}
