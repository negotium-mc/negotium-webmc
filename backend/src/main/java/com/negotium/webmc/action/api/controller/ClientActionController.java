package com.negotium.webmc.action.api.controller;

import com.negotium.webmc.action.api.dto.ActionResponse;
import com.negotium.webmc.action.api.dto.CreateActionRequest;
import com.negotium.webmc.action.model.Action;
import com.negotium.webmc.action.service.ActionQueueService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/client/tasks")
public class ClientActionController {

    private final ActionQueueService actionQueueService;

    public ClientActionController(ActionQueueService actionQueueService) {
        this.actionQueueService = actionQueueService;
    }

    @PostMapping
    public ResponseEntity<ActionResponse> createAction(@RequestBody CreateActionRequest request) {
        Action created = actionQueueService.createAction(request.type(), request.payload(), request.createdBy());
        return ResponseEntity.status(HttpStatus.CREATED).body(ActionResponse.fromEntity(created));
    }

    @GetMapping
    public List<ActionResponse> getActions() {
        return actionQueueService.getAllActions().stream()
                .map(ActionResponse::fromEntity)
                .toList();
    }
}
