package com.negotium.webmc.project.api.dto;

import com.negotium.webmc.project.model.ProjectStatus;

public record UpdateProjectStatusRequest(
        ProjectStatus status
) {
}
