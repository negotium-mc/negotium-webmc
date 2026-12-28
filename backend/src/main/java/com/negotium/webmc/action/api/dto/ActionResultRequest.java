package com.negotium.webmc.action.api.dto;

import com.negotium.webmc.action.model.ActionStatus;

import java.util.Map;

public record ActionResultRequest(
        Long id,
        ActionStatus status,
        Map<String, Object> result
) {
}
