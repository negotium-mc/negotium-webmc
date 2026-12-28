package com.negotium.webmc.action.api.dto;

import com.negotium.webmc.action.model.Action;
import com.negotium.webmc.action.model.ActionStatus;

public record ActionResultResponse(
        Long id,
        ActionStatus status,
        String resultMessage
) {
    public static ActionResultResponse fromEntity(Action action) {
        Object message = action.getResult() == null ? null : action.getResult().get("message");
        return new ActionResultResponse(
                action.getId(),
                action.getStatus(),
                message == null ? null : message.toString()
        );
    }
}
