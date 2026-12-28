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
        String resultMessage,
        Instant createdAt
) {
    public static ActionResponse fromEntity(Action action) {
        Object message = action.getResult() == null ? null : action.getResult().get("message");
        return new ActionResponse(
                action.getId(),
                action.getType(),
                action.getPayload(),
                action.getStatus(),
                message == null ? null : message.toString(),
                action.getCreatedAt()
        );
    }
}
