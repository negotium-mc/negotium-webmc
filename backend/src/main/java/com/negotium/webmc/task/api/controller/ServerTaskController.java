// Контроллер серверных эндпоинтов задач: выдаёт ожидающие задачи воркеру/моду
// и принимает результат выполнения по ID задачи.

package com.negotium.webmc.task.api.controller;

import com.negotium.webmc.task.api.dto.PollTasksResponse;
import com.negotium.webmc.task.api.dto.TaskResponse;
import com.negotium.webmc.task.api.dto.TaskResultRequest;
import com.negotium.webmc.task.api.dto.TaskResultResponse;
import com.negotium.webmc.task.model.Task;
import com.negotium.webmc.task.service.TaskQueueService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/servers/tasks")
public class ServerTaskController {

    private final TaskQueueService taskQueueService;

    public ServerTaskController(TaskQueueService taskQueueService) {
        this.taskQueueService = taskQueueService;
    }

    @GetMapping
    public PollTasksResponse pollTasks(@RequestParam(name = "limit", defaultValue = "10") int limit) {
        List<TaskResponse> tasks = taskQueueService.pollPendingTasks(limit).stream()
                .map(TaskResponse::fromEntity)
                .toList();
        return new PollTasksResponse(tasks);
    }

    @PostMapping("/{id}/result")
    public TaskResultResponse submitResult(
            @PathVariable("id") UUID id,
            @RequestBody TaskResultRequest request
    ) {
        Task updated = taskQueueService.submitResult(id, request.status(), request.message());
        return TaskResultResponse.fromEntity(updated);
    }
}