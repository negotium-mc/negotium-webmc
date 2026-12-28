package com.negotium.webmc.project.api.controller;

import com.negotium.webmc.project.api.dto.*;
import com.negotium.webmc.project.service.ProjectService;
import com.negotium.webmc.security.JwtClaims;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/projects")
public class ProjectController {

    private final ProjectService projectService;

    public ProjectController(ProjectService projectService) {
        this.projectService = projectService;
    }

    @PostMapping
    public ResponseEntity<ProjectResponse> createProject(
            @RequestBody CreateProjectRequest request,
            @AuthenticationPrincipal Jwt jwt
    ) {
        var project = projectService.createProject(
                request.title(),
                request.description(),
                JwtClaims.userId(jwt)
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(ProjectResponse.fromEntity(project));
    }

    @PutMapping("/{projectId}/status")
    public ProjectResponse updateStatus(
            @PathVariable("projectId") Long projectId,
            @RequestBody UpdateProjectStatusRequest request
    ) {
        return ProjectResponse.fromEntity(projectService.updateProjectStatus(projectId, request.status()));
    }

    @PostMapping("/{projectId}/tasks")
    public ResponseEntity<TaskResponse> addTask(
            @PathVariable("projectId") Long projectId,
            @RequestBody CreateTaskRequest request
    ) {
        var task = projectService.addTask(projectId, request.description());
        return ResponseEntity.status(HttpStatus.CREATED).body(TaskResponse.fromEntity(task));
    }
}
