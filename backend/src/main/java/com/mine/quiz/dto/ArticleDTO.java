package com.mine.quiz.dto;

import com.mine.quiz.model.Article;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ArticleDTO {
    private Long id;
    private String title;
    private String content;
    private String author;
    private LocalDateTime publishedAt;
    private Integer readingTimeMinutes;
    private String excerpt;
    private Boolean hasQuiz;
    private LocalDateTime createdAt;
    
    public static ArticleDTO fromEntity(Article article) {
        ArticleDTO dto = new ArticleDTO();
        dto.setId(article.getId());
        dto.setTitle(article.getTitle());
        dto.setContent(article.getContent());
        dto.setAuthor(article.getAuthor());
        dto.setPublishedAt(article.getPublishedAt());
        dto.setReadingTimeMinutes(article.getReadingTimeMinutes());
        dto.setExcerpt(article.getExcerpt());
        dto.setHasQuiz(article.getQuiz() != null && 
            article.getQuiz().getStatus() == com.mine.quiz.model.Quiz.QuizStatus.COMPLETED);
        dto.setCreatedAt(article.getCreatedAt());
        return dto;
    }
}
