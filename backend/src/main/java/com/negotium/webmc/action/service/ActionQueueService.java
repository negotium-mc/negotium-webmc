package com.negotium.webmc.action.service;

import com.negotium.webmc.action.model.Action;
import com.negotium.webmc.action.model.ActionStatus;
import com.negotium.webmc.action.repository.ActionRepository;
import com.negotium.webmc.user.model.User;
import com.negotium.webmc.user.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

@Service
public class ActionQueueService {

    private final ActionRepository actionRepository;
    private final UserRepository userRepository;

    public ActionQueueService(ActionRepository actionRepository, UserRepository userRepository) {
        this.actionRepository = actionRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public Action createAction(String type, Map<String, Object> payload, Long createdBy) {
        if (type == null || type.isBlank()) {
            throw new IllegalArgumentException("Field type must not be empty");
        }
        if (payload == null || payload.isEmpty()) {
            throw new IllegalArgumentException("Field payload must not be empty");
        }
        if (createdBy == null) {
            throw new IllegalArgumentException("Field createdBy must not be null");
        }

        User author = userRepository.findById(createdBy)
                .orElseThrow(() -> new NoSuchElementException("User not found: " + createdBy));

        Action action = new Action();
        action.setType(type.trim());
        action.setPayload(payload);
        action.setStatus(ActionStatus.PENDING);
        action.setCreatedBy(author);
        action.setCreatedAt(Instant.now());

        return actionRepository.save(action);
    }

    @Transactional(readOnly = true)
    public List<Action> getAllActions() {
        return actionRepository.findAllByOrderByCreatedAtDesc();
    }

    @Transactional
    public List<Action> pollPendingActions(int limit) {
        int safeLimit = Math.max(1, Math.min(limit, 50));
        return actionRepository.claimPendingActions(safeLimit);
    }

    @Transactional
    public Action submitResult(Long actionId, ActionStatus status, String message) {
        if (status != ActionStatus.COMPLETED && status != ActionStatus.FAILED) {
            throw new IllegalArgumentException("Final status must be COMPLETED or FAILED");
        }

        Action action = actionRepository.findById(actionId)
                .orElseThrow(() -> new NoSuchElementException("Action not found: " + actionId));

        action.setStatus(status);
        action.setResult(message == null ? null : Map.of("message", message));
        action.setCompletedAt(Instant.now());

        return actionRepository.save(action);
    }
}
