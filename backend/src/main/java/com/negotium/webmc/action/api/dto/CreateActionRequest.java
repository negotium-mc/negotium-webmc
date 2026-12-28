package com.negotium.webmc.action.api.dto;

import java.util.Map;

public record CreateActionRequest(
        String type,
        Map<String, Object> payload,
        Long createdBy
) {
}
