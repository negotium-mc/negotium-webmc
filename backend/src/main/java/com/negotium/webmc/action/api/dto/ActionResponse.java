package com.negotium.webmc.action.api.dto;

import com.negotium.webmc.action.model.Action;
import com.negotium.webmc.action.model.ActionStatus;

import java.time.Instant;
import java.util.Map;

public record ActionResponse(
        Long id,
        String type,
        Map<String, Object> payload,
        ActionStatus status,
        Long createdBy,
        Instant createdAt,
        Instant completedAt,
        Map<String, Object> result
) {
    public static ActionResponse fromEntity(Action action) {
        return new ActionResponse(
                action.getId(),
                action.getType(),
                action.getPayload(),
                action.getStatus(),
                action.getCreatedBy().getId(),
                action.getCreatedAt(),
                action.getCompletedAt(),
                action.getResult()
        );
    }
}
