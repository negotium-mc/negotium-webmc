package com.negotium.webmc.action.api.controller;

import com.negotium.webmc.action.api.dto.*;
import com.negotium.webmc.action.service.ActionQueueService;
import com.negotium.webmc.security.JwtClaims;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/actions")
public class ActionController {

    private final ActionQueueService actionQueueService;

    public ActionController(ActionQueueService actionQueueService) {
        this.actionQueueService = actionQueueService;
    }

    @PostMapping
    public ResponseEntity<ActionResponse> createAction(
            @RequestBody CreateActionRequest request,
            @AuthenticationPrincipal Jwt jwt
    ) {
        var action = actionQueueService.createAction(
                request.type(),
                request.payload(),
                JwtClaims.userId(jwt)
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(ActionResponse.fromEntity(action));
    }

    @PostMapping("/claim")
    public List<ClaimedActionResponse> claimActions(
            @RequestParam(name = "batchSize", defaultValue = "10") int batchSize
    ) {
        return actionQueueService.claimPendingActions(batchSize).stream()
                .map(ClaimedActionResponse::fromEntity)
                .toList();
    }

    @PostMapping("/{actionId}/result")
    public ActionResponse completeAction(
            @PathVariable("actionId") Long actionId,
            @RequestBody CompleteActionRequest request
    ) {
        return ActionResponse.fromEntity(
                actionQueueService.completeAction(actionId, request.status(), request.result())
        );
    }

    @PostMapping("/reset-stale")
    public ResetStaleActionsResponse resetStaleActions() {
        return new ResetStaleActionsResponse(actionQueueService.resetStaleInProgressActions());
    }
}
