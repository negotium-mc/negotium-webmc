package com.negotium.webmc.action.api.dto;

import com.negotium.webmc.action.model.Action;

import java.util.Map;

public record ClaimedActionResponse(
        Long id,
        String type,
        Map<String, Object> payload
) {
    public static ClaimedActionResponse fromEntity(Action action) {
        return new ClaimedActionResponse(action.getId(), action.getType(), action.getPayload());
    }
}
