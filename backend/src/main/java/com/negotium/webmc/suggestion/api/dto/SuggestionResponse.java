package com.negotium.webmc.suggestion.api.dto;

import com.negotium.webmc.suggestion.model.Suggestion;
import com.negotium.webmc.suggestion.model.SuggestionStatus;

import java.time.Instant;

public record SuggestionResponse(
        Long id,
        String title,
        String description,
        SuggestionStatus status,
        Instant createdAt,
        Long authorId
) {
    public static SuggestionResponse fromEntity(Suggestion suggestion) {
        return new SuggestionResponse(
                suggestion.getId(),
                suggestion.getTitle(),
                suggestion.getDescription(),
                suggestion.getStatus(),
                suggestion.getCreatedAt(),
                suggestion.getAuthor().getId()
        );
    }
}
