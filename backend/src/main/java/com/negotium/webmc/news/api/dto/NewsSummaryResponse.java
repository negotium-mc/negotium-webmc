package com.negotium.webmc.news.api.dto;

import com.negotium.webmc.news.repository.NewsSummaryProjection;

import java.time.Instant;

public record NewsSummaryResponse(
        Long id,
        String title,
        Instant publishedAt
) {
    public static NewsSummaryResponse fromProjection(NewsSummaryProjection projection) {
        return new NewsSummaryResponse(
                projection.getId(),
                projection.getTitle(),
                projection.getPublishedAt()
        );
    }
}
