package com.negotium.webmc.project.api.dto;

import com.negotium.webmc.project.repository.PlayerDoneTasksProjection;

public record PlayerDoneTasksResponse(
        String player,
        Long doneTasks
) {
    public static PlayerDoneTasksResponse fromProjection(PlayerDoneTasksProjection projection) {
        return new PlayerDoneTasksResponse(projection.getPlayer(), projection.getDoneTasks());
    }
}
