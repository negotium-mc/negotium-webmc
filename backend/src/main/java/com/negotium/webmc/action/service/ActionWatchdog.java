package com.negotium.webmc.action.service;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class ActionWatchdog {

    private final ActionQueueService actionQueueService;

    public ActionWatchdog(ActionQueueService actionQueueService) {
        this.actionQueueService = actionQueueService;
    }

    @Scheduled(fixedDelayString = "${app.actions.reset-stale-delay-ms:60000}")
    public void resetStaleActions() {
        actionQueueService.resetStaleInProgressActions();
    }
}
