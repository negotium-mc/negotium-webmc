// Контроллер серверных эндпоинтов задач: выдаёт ожидающие задачи воркеру/моду
// и принимает результат выполнения по ID задачи.

package com.negotium.mcplatform.task.api;

import com.negotium.mcplatform.task.api.dto.PollTasksResponse;
import com.negotium.mcplatform.task.api.dto.TaskResponse;
import com.negotium.mcplatform.task.api.dto.TaskResultRequest;
import com.negotium.mcplatform.task.api.dto.TaskResultResponse;
import com.negotium.mcplatform.task.model.Task;
import com.negotium.mcplatform.task.service.TaskQueueService;
import java.util.List;
import java.util.UUID;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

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