// Контроллер клиентских эндпоинтов задач: создаёт новые задачи с сайта и отдаёт
// список задач для отображения статусов на фронтенде.

package com.negotium.webmc.task.api.controller;

import com.negotium.webmc.task.api.dto.CreateTaskRequest;
import com.negotium.webmc.task.api.dto.TaskResponse;
import com.negotium.webmc.task.model.Task;
import com.negotium.webmc.task.service.TaskQueueService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/client/tasks")
public class ClientTaskController {

    private final TaskQueueService taskQueueService;

    public ClientTaskController(TaskQueueService taskQueueService) {
        this.taskQueueService = taskQueueService;
    }

    @PostMapping
    public ResponseEntity<TaskResponse> createTask(@RequestBody CreateTaskRequest request) {
        Task created = taskQueueService.createTask(request.type(), request.payload());
        return ResponseEntity.status(HttpStatus.CREATED).body(TaskResponse.fromEntity(created));
    }

    @GetMapping
    public List<TaskResponse> getTasks() {
        return taskQueueService.getAllTasks().stream()
                .map(TaskResponse::fromEntity)
                .toList();
    }
}