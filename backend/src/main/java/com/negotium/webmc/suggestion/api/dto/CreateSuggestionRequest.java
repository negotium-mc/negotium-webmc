package com.negotium.webmc.suggestion.api.dto;

public record CreateSuggestionRequest(
        String title,
        String description
) {
}
