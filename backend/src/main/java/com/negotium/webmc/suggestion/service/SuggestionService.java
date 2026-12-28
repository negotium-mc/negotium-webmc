package com.negotium.webmc.suggestion.service;

import com.negotium.webmc.suggestion.model.Suggestion;
import com.negotium.webmc.suggestion.model.SuggestionStatus;
import com.negotium.webmc.suggestion.model.Vote;
import com.negotium.webmc.suggestion.model.VoteId;
import com.negotium.webmc.suggestion.repository.SuggestionRatingProjection;
import com.negotium.webmc.suggestion.repository.SuggestionRepository;
import com.negotium.webmc.suggestion.repository.VoteRepository;
import com.negotium.webmc.user.model.User;
import com.negotium.webmc.user.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class SuggestionService {

    private final SuggestionRepository suggestionRepository;
    private final VoteRepository voteRepository;
    private final UserRepository userRepository;

    public SuggestionService(
            SuggestionRepository suggestionRepository,
            VoteRepository voteRepository,
            UserRepository userRepository
    ) {
        this.suggestionRepository = suggestionRepository;
        this.voteRepository = voteRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public Suggestion createSuggestion(Long authorId, String title, String description) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Field title must not be empty");
        }
        if (authorId == null) {
            throw new IllegalArgumentException("Field authorId must not be null");
        }

        User author = userRepository.findById(authorId)
                .orElseThrow(() -> new NoSuchElementException("User not found: " + authorId));

        Suggestion suggestion = new Suggestion();
        suggestion.setAuthor(author);
        suggestion.setTitle(title.trim());
        suggestion.setDescription(description);
        return suggestionRepository.save(suggestion);
    }

    @Transactional
    public Vote vote(Long suggestionId, Long userId) {
        if (userId == null) {
            throw new IllegalArgumentException("Field userId must not be null");
        }

        Suggestion suggestion = suggestionRepository.findById(suggestionId)
                .orElseThrow(() -> new NoSuchElementException("Suggestion not found: " + suggestionId));
        if (suggestion.getStatus() != SuggestionStatus.OPEN) {
            throw new IllegalStateException("Cannot vote for a closed suggestion");
        }

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new NoSuchElementException("User not found: " + userId));

        VoteId voteId = new VoteId(suggestionId, userId);
        if (voteRepository.existsById(voteId)) {
            throw new IllegalStateException("User has already voted for this suggestion");
        }

        Vote vote = new Vote();
        vote.setId(voteId);
        vote.setSuggestion(suggestion);
        vote.setUser(user);
        return voteRepository.save(vote);
    }

    @Transactional(readOnly = true)
    public List<SuggestionRatingProjection> getRating() {
        return suggestionRepository.findOpenSuggestionsRating();
    }
}
