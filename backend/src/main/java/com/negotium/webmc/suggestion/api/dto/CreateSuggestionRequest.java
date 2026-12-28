package com.negotium.webmc.suggestion.api.dto;

public record CreateSuggestionRequest(
        Long authorId,
        String title,
        String description
) {
}
