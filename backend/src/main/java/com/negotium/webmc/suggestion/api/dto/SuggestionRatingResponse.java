package com.negotium.webmc.suggestion.api.dto;

import com.negotium.webmc.suggestion.repository.SuggestionRatingProjection;

public record SuggestionRatingResponse(
        String title,
        String author,
        Long votes,
        Long rank
) {
    public static SuggestionRatingResponse fromProjection(SuggestionRatingProjection projection) {
        return new SuggestionRatingResponse(
                projection.getTitle(),
                projection.getAuthor(),
                projection.getVotes(),
                projection.getRank()
        );
    }
}
