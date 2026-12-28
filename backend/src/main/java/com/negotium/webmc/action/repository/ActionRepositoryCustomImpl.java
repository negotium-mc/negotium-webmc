package com.negotium.webmc.action.repository;

import com.negotium.webmc.action.model.Action;
import com.negotium.webmc.action.model.ActionStatus;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public class ActionRepositoryCustomImpl implements ActionRepositoryCustom {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    @Transactional
    @SuppressWarnings("unchecked")
    public List<Action> claimPendingActions(int batchSize) {
        List<Long> ids = entityManager.createNativeQuery("""
                        SELECT id
                        FROM actions
                        WHERE status = 'pending'
                        ORDER BY created_at, id
                        LIMIT :batchSize
                        FOR UPDATE SKIP LOCKED
                        """, Long.class)
                .setParameter("batchSize", batchSize)
                .getResultList();

        if (ids.isEmpty()) {
            return List.of();
        }

        List<Action> actions = entityManager.createQuery("""
                        SELECT a
                        FROM Action a
                        WHERE a.id IN :ids
                        ORDER BY a.createdAt, a.id
                        """, Action.class)
                .setParameter("ids", ids)
                .getResultList();

        for (Action action : actions) {
            action.setStatus(ActionStatus.IN_PROGRESS);
        }

        return actions;
    }
}
