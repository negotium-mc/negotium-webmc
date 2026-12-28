package com.negotium.webmc.news.api.controller;

import com.negotium.webmc.news.api.dto.CreateNewsRequest;
import com.negotium.webmc.news.api.dto.NewsDetailResponse;
import com.negotium.webmc.news.api.dto.NewsSummaryResponse;
import com.negotium.webmc.news.service.NewsService;
import com.negotium.webmc.security.JwtClaims;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/news")
public class NewsController {

    private final NewsService newsService;

    public NewsController(NewsService newsService) {
        this.newsService = newsService;
    }

    @PostMapping
    public ResponseEntity<NewsDetailResponse> createNews(
            @RequestBody CreateNewsRequest request,
            @AuthenticationPrincipal Jwt jwt
    ) {
        var post = newsService.createNews(request.title(), request.content(), JwtClaims.userId(jwt));
        return ResponseEntity.status(HttpStatus.CREATED).body(NewsDetailResponse.fromEntity(post));
    }

    @GetMapping
    public List<NewsSummaryResponse> listNews(
            @RequestParam(name = "limit", defaultValue = "10") int limit,
            @RequestParam(name = "offset", defaultValue = "0") int offset
    ) {
        return newsService.listNews(limit, offset).stream()
                .map(NewsSummaryResponse::fromProjection)
                .toList();
    }

    @GetMapping("/{postId}")
    public NewsDetailResponse getNews(@PathVariable("postId") Long postId) {
        return NewsDetailResponse.fromEntity(newsService.getNews(postId));
    }
}
