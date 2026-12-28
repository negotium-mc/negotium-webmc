package com.negotium.webmc.project.api.dto;

import com.negotium.webmc.project.model.Project;
import com.negotium.webmc.project.model.ProjectStatus;

import java.time.Instant;

public record ProjectResponse(
        Long id,
        String title,
        String description,
        ProjectStatus status,
        Long createdBy,
        Instant completedAt
) {
    public static ProjectResponse fromEntity(Project project) {
        return new ProjectResponse(
                project.getId(),
                project.getTitle(),
                project.getDescription(),
                project.getStatus(),
                project.getCreatedBy().getId(),
                project.getCompletedAt()
        );
    }
}
