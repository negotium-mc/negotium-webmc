package com.negotium.webmc.suggestion.repository;

public interface SuggestionRatingProjection {

    String getTitle();

    String getAuthor();

    Long getVotes();

    Long getRank();
}
