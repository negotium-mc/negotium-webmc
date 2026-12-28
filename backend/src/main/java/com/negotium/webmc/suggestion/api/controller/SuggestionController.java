package com.negotium.webmc.suggestion.api.controller;

import com.negotium.webmc.suggestion.api.dto.*;
import com.negotium.webmc.suggestion.service.SuggestionService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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
            @RequestBody CreateSuggestionRequest request
    ) {
        var suggestion = suggestionService.createSuggestion(
                request.authorId(),
                request.title(),
                request.description()
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(SuggestionResponse.fromEntity(suggestion));
    }

    @PostMapping("/{suggestionId}/votes")
    public ResponseEntity<VoteResponse> vote(
            @PathVariable("suggestionId") Long suggestionId,
            @RequestBody VoteRequest request
    ) {
        var vote = suggestionService.vote(suggestionId, request.userId());
        return ResponseEntity.status(HttpStatus.CREATED).body(VoteResponse.fromEntity(vote));
    }

    @GetMapping("/rating")
    public List<SuggestionRatingResponse> getRating() {
        return suggestionService.getRating().stream()
                .map(SuggestionRatingResponse::fromProjection)
                .toList();
    }
}
