package com.negotium.webmc.action.service;

import com.negotium.webmc.action.model.Action;
import com.negotium.webmc.action.model.ActionStatus;
import com.negotium.webmc.action.repository.ActionRepository;
import com.negotium.webmc.user.model.User;
import com.negotium.webmc.user.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tools.jackson.databind.ObjectMapper;

import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

@Service
public class ActionQueueService {

    private final ActionRepository actionRepository;
    private final UserRepository userRepository;
    private final ObjectMapper objectMapper;

    public ActionQueueService(
            ActionRepository actionRepository,
            UserRepository userRepository,
            ObjectMapper objectMapper
    ) {
        this.actionRepository = actionRepository;
        this.userRepository = userRepository;
        this.objectMapper = objectMapper;
    }

    @Transactional
    public Action createAction(String type, Map<String, Object> payload, Long createdBy) {
        if (type == null || type.isBlank()) {
            throw new IllegalArgumentException("Field type must not be empty");
        }
        if (createdBy == null) {
            throw new IllegalArgumentException("Field createdBy must not be null");
        }

        User author = userRepository.findById(createdBy)
                .orElseThrow(() -> new NoSuchElementException("User not found: " + createdBy));

        Action action = new Action();
        action.setType(type.trim());
        action.setPayload(payload == null ? Map.of() : payload);
        action.setStatus(ActionStatus.PENDING);
        action.setCreatedBy(author);
        action.setCreatedAt(Instant.now());
        return actionRepository.save(action);
    }

    @Transactional
    public List<Action> claimPendingActions(int limit) {
        int safeLimit = Math.max(1, Math.min(limit, 50));
        return actionRepository.claimPendingActions(safeLimit);
    }

    @Transactional
    public Action completeAction(Long actionId, ActionStatus status, Map<String, Object> result) {
        if (status != ActionStatus.COMPLETED && status != ActionStatus.FAILED) {
            throw new IllegalArgumentException("Final status must be COMPLETED or FAILED");
        }

        String resultJson = result == null ? null : objectMapper.writeValueAsString(result);
        int updated = actionRepository.completeAction(actionId, status.getDbValue(), resultJson);
        if (updated == 0) {
            throw new IllegalStateException("Action not found or not in_progress: " + actionId);
        }

        return actionRepository.findById(actionId)
                .orElseThrow(() -> new NoSuchElementException("Action not found: " + actionId));
    }

    @Transactional
    public int resetStaleInProgressActions() {
        return actionRepository.resetStaleInProgressActions();
    }
}
