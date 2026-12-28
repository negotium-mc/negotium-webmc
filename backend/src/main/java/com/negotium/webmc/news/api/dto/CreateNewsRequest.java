package com.negotium.webmc.news.api.dto;

public record CreateNewsRequest(
        String title,
        String content,
        Long authorId
) {
}
