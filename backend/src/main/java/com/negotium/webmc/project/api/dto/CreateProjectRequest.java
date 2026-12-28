package com.negotium.webmc.project.api.dto;

public record CreateProjectRequest(
        String title,
        String description,
        Long creatorId
) {
}
