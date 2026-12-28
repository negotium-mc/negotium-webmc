package com.negotium.webmc.news.api.dto;

import com.negotium.webmc.news.model.NewsPost;

import java.time.Instant;

public record NewsDetailResponse(
        Long id,
        String title,
        String content,
        Instant publishedAt,
        String author
) {
    public static NewsDetailResponse fromEntity(NewsPost post) {
        return new NewsDetailResponse(
                post.getId(),
                post.getTitle(),
                post.getContent(),
                post.getPublishedAt(),
                post.getAuthor().getNickname()
        );
    }
}
