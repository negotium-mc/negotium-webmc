package com.negotium.webmc.news.repository;

import java.time.Instant;

public interface NewsSummaryProjection {

    Long getId();

    String getTitle();

    Instant getPublishedAt();
}
