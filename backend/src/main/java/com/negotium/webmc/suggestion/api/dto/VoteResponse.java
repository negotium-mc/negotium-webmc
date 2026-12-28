package com.negotium.webmc.suggestion.api.dto;

import com.negotium.webmc.suggestion.model.Vote;

import java.time.Instant;

public record VoteResponse(
        Long suggestionId,
        Long userId,
        Instant createdAt
) {
    public static VoteResponse fromEntity(Vote vote) {
        return new VoteResponse(
                vote.getId().getSuggestionId(),
                vote.getId().getUserId(),
                vote.getCreatedAt()
        );
    }
}
