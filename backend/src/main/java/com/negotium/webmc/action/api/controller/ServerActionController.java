package com.negotium.webmc.action.api.controller;

import com.negotium.webmc.action.api.dto.ActionResultRequest;
import com.negotium.webmc.action.api.dto.PollActionResponse;
import com.negotium.webmc.action.model.Action;
import com.negotium.webmc.action.service.ActionQueueService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/server/actions")
public class ServerActionController {

    private final ActionQueueService actionQueueService;

    public ServerActionController(ActionQueueService actionQueueService) {
        this.actionQueueService = actionQueueService;
    }

    @GetMapping
    public List<PollActionResponse> pollActions(@RequestParam(name = "limit", defaultValue = "10") int limit) {
        return actionQueueService.pollPendingActions(limit).stream()
                .map(PollActionResponse::fromEntity)
                .toList();
    }

    @PostMapping
    public boolean submitResult(
            @RequestBody ActionResultRequest request
    ) {
        Action updated = actionQueueService.submitResult(request.id(), request.status(), request.result());
        return updated != null;
    }
}
