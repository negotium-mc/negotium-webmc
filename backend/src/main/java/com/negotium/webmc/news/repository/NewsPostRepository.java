package com.negotium.webmc.news.repository;

import com.negotium.webmc.news.model.NewsPost;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface NewsPostRepository extends JpaRepository<NewsPost, Long> {

    @Query(
            value = """
                    SELECT id,
                           title,
                           published_at AS "publishedAt"
                    FROM news_posts
                    ORDER BY published_at DESC, id DESC
                    LIMIT :limit OFFSET :offset
                    """,
            nativeQuery = true
    )
    List<NewsSummaryProjection> findNewsList(@Param("limit") int limit, @Param("offset") int offset);

    @Query("SELECT n FROM NewsPost n JOIN FETCH n.author WHERE n.id = :postId")
    Optional<NewsPost> findPostWithAuthor(@Param("postId") Long postId);
}
