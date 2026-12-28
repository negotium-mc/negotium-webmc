package com.negotium.webmc.action.api.dto;

import com.negotium.webmc.action.model.ActionStatus;

public record ActionResultRequest(
        ActionStatus status,
        String message
) {
}
