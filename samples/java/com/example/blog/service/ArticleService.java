package com.example.blog.service;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class ArticleService {
    public Map<String, Object> publicPage(int page, int size, String q) {
        return Map.of(
                "page", page,
                "size", size,
                "q", q == null ? "" : q,
                "total", 2,
                "items", List.of(
                        Map.of("id", 1, "title", "Hello Blog", "summary", "First post summary"),
                        Map.of("id", 2, "title", "Spring Boot Tips", "summary", "Practical notes")
                )
        );
    }

    public Map<String, Object> publicDetail(Long id) {
        return Map.of(
                "id", id,
                "title", "Sample Article",
                "contentHtml", "<p>This is a <strong>showcase</strong> article body.</p>",
                "viewCount", 42
        );
    }
}