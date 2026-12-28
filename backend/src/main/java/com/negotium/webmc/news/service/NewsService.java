package com.negotium.webmc.news.service;

import com.negotium.webmc.news.model.NewsPost;
import com.negotium.webmc.news.repository.NewsPostRepository;
import com.negotium.webmc.news.repository.NewsSummaryProjection;
import com.negotium.webmc.user.model.User;
import com.negotium.webmc.user.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class NewsService {

    private final NewsPostRepository newsPostRepository;
    private final UserRepository userRepository;

    public NewsService(NewsPostRepository newsPostRepository, UserRepository userRepository) {
        this.newsPostRepository = newsPostRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public NewsPost createNews(String title, String content, Long authorId) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Field title must not be empty");
        }
        if (content == null || content.isBlank()) {
            throw new IllegalArgumentException("Field content must not be empty");
        }
        if (authorId == null) {
            throw new IllegalArgumentException("Field authorId must not be null");
        }

        User author = userRepository.findById(authorId)
                .orElseThrow(() -> new NoSuchElementException("User not found: " + authorId));

        NewsPost post = new NewsPost();
        post.setTitle(title.trim());
        post.setContent(content);
        post.setAuthor(author);
        return newsPostRepository.save(post);
    }

    @Transactional(readOnly = true)
    public List<NewsSummaryProjection> listNews(int limit, int offset) {
        if (limit <= 0) {
            throw new IllegalArgumentException("Field limit must be positive");
        }
        if (offset < 0) {
            throw new IllegalArgumentException("Field offset must not be negative");
        }
        return newsPostRepository.findNewsList(limit, offset);
    }

    @Transactional(readOnly = true)
    public NewsPost getNews(Long postId) {
        return newsPostRepository.findPostWithAuthor(postId)
                .orElseThrow(() -> new NoSuchElementException("News post not found: " + postId));
    }
}
