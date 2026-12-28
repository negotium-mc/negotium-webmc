package com.negotium.webmc.action.api.dto;

import com.negotium.webmc.action.model.Action;

import java.util.Map;

public record PollActionResponse(
        Long id,
        String type,
        Map<String, Object> payload
) {
    public static PollActionResponse fromEntity(Action action) {
        return new PollActionResponse(
                action.getId(),
                action.getType(),
                action.getPayload()
        );
    }
}
