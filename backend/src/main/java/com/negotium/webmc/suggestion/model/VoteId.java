package com.negotium.webmc.suggestion.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class VoteId implements Serializable {

    @Column(name = "suggestion_id")
    private Long suggestionId;

    @Column(name = "user_id")
    private Long userId;

    public VoteId() {
    }

    public VoteId(Long suggestionId, Long userId) {
        this.suggestionId = suggestionId;
        this.userId = userId;
    }

    public Long getSuggestionId() {
        return suggestionId;
    }

    public void setSuggestionId(Long suggestionId) {
        this.suggestionId = suggestionId;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof VoteId voteId)) {
            return false;
        }
        return Objects.equals(suggestionId, voteId.suggestionId)
                && Objects.equals(userId, voteId.userId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(suggestionId, userId);
    }
}
