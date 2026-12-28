package com.negotium.webmc.project.api.controller;

import com.negotium.webmc.project.api.dto.AssignTaskRequest;
import com.negotium.webmc.project.api.dto.PlayerDoneTasksResponse;
import com.negotium.webmc.project.api.dto.TaskResponse;
import com.negotium.webmc.project.api.dto.UpdateTaskStatusRequest;
import com.negotium.webmc.project.service.ProjectService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/tasks")
public class TaskController {

    private final ProjectService projectService;

    public TaskController(ProjectService projectService) {
        this.projectService = projectService;
    }

    @PutMapping("/{taskId}/assignee")
    public TaskResponse assignTask(
            @PathVariable("taskId") Long taskId,
            @RequestBody AssignTaskRequest request
    ) {
        return TaskResponse.fromEntity(projectService.assignTask(taskId, request.userId()));
    }

    @PutMapping("/{taskId}/status")
    public TaskResponse updateStatus(
            @PathVariable("taskId") Long taskId,
            @RequestBody UpdateTaskStatusRequest request
    ) {
        return TaskResponse.fromEntity(projectService.updateTaskStatus(taskId, request.status()));
    }

    @GetMapping("/top-players")
    public List<PlayerDoneTasksResponse> getTopPlayers(
            @RequestParam(name = "topN", defaultValue = "10") int topN
    ) {
        return projectService.getTopPlayers(topN).stream()
                .map(PlayerDoneTasksResponse::fromProjection)
                .toList();
    }
}
