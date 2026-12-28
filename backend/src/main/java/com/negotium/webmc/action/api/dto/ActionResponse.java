package com.negotium.webmc.action.api.dto;

import com.negotium.webmc.action.model.Action;
import com.negotium.webmc.action.model.ActionStatus;

import java.time.Instant;
import java.util.Map;

public record ActionResponse(
        Long id,
        String type,
        ActionStatus status,
        Map<String, Object> payload,
        Map<String, Object> result,
        Instant createdAt,
        Instant completedAt
) {
    public static ActionResponse fromEntity(Action action) {
        return new ActionResponse(
                action.getId(),
                action.getType(),
                action.getStatus(),
                action.getPayload(),
                action.getResult(),
                action.getCreatedAt(),
                action.getCompletedAt()
        );
    }
}
