package com.negotium.webmc.suggestion.api.controller;

import com.negotium.webmc.security.JwtClaims;
import com.negotium.webmc.suggestion.api.dto.CreateSuggestionRequest;
import com.negotium.webmc.suggestion.api.dto.SuggestionRatingResponse;
import com.negotium.webmc.suggestion.api.dto.SuggestionResponse;
import com.negotium.webmc.suggestion.api.dto.VoteResponse;
import com.negotium.webmc.suggestion.service.SuggestionService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/suggestions")
public class SuggestionController {

    private final SuggestionService suggestionService;

    public SuggestionController(SuggestionService suggestionService) {
        this.suggestionService = suggestionService;
    }

    @PostMapping
    public ResponseEntity<SuggestionResponse> createSuggestion(
            @RequestBody CreateSuggestionRequest request,
            @AuthenticationPrincipal Jwt jwt
    ) {
        var suggestion = suggestionService.createSuggestion(
                JwtClaims.userId(jwt),
                request.title(),
                request.description()
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(SuggestionResponse.fromEntity(suggestion));
    }

    @PostMapping("/{suggestionId}/votes")
    public ResponseEntity<VoteResponse> vote(
            @PathVariable("suggestionId") Long suggestionId,
            @AuthenticationPrincipal Jwt jwt
    ) {
        var vote = suggestionService.vote(suggestionId, JwtClaims.userId(jwt));
        return ResponseEntity.status(HttpStatus.CREATED).body(VoteResponse.fromEntity(vote));
    }

    @GetMapping("/rating")
    public List<SuggestionRatingResponse> getRating() {
        return suggestionService.getRating().stream()
                .map(SuggestionRatingResponse::fromProjection)
                .toList();
    }
}
