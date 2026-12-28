package com.negotium.webmc.action.repository;

import com.negotium.webmc.action.model.Action;

import java.util.List;

public interface ActionRepositoryCustom {

    List<Action> claimPendingActions(int batchSize);
}
