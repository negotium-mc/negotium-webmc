package com.negotium.webmc.suggestion.repository;

import com.negotium.webmc.suggestion.model.Suggestion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface SuggestionRepository extends JpaRepository<Suggestion, Long> {

    @Query(
            value = """
                    SELECT s.title AS "title",
                           u.nickname AS "author",
                           COUNT(v.suggestion_id) AS "votes",
                           DENSE_RANK() OVER (ORDER BY COUNT(v.suggestion_id) DESC) AS "rank"
                    FROM suggestions s
                    JOIN users u ON u.id = s.author_id
                    LEFT JOIN votes v ON v.suggestion_id = s.id
                    WHERE s.status = 'open'
                    GROUP BY s.id, s.title, u.nickname
                    ORDER BY "rank", s.id
                    """,
            nativeQuery = true
    )
    List<SuggestionRatingProjection> findOpenSuggestionsRating();
}
