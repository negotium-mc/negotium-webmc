package com.negotium.webmc.action.api.controller;

import com.negotium.webmc.action.api.dto.ActionResponse;
import com.negotium.webmc.action.api.dto.ActionResultRequest;
import com.negotium.webmc.action.api.dto.ActionResultResponse;
import com.negotium.webmc.action.api.dto.PollActionsResponse;
import com.negotium.webmc.action.model.Action;
import com.negotium.webmc.action.service.ActionQueueService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/servers/tasks")
public class ServerActionController {

    private final ActionQueueService actionQueueService;

    public ServerActionController(ActionQueueService actionQueueService) {
        this.actionQueueService = actionQueueService;
    }

    @GetMapping
    public PollActionsResponse pollActions(@RequestParam(name = "limit", defaultValue = "10") int limit) {
        List<ActionResponse> tasks = actionQueueService.pollPendingActions(limit).stream()
                .map(ActionResponse::fromEntity)
                .toList();
        return new PollActionsResponse(tasks);
    }

    @PostMapping("/{id}/result")
    public ActionResultResponse submitResult(
            @PathVariable("id") Long id,
            @RequestBody ActionResultRequest request
    ) {
        Action updated = actionQueueService.submitResult(id, request.status(), request.message());
        return ActionResultResponse.fromEntity(updated);
    }
}
