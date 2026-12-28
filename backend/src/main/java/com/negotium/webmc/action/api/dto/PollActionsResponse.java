package com.negotium.webmc.action.api.dto;

import java.util.List;

public record PollActionsResponse(
        List<ActionResponse> tasks
) {
}
