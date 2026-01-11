package com.mine.quiz.dto;

import com.mine.quiz.model.Question;
import com.mine.quiz.model.Quiz;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class QuizDTO {
    private Long id;
    private Long articleId;
    private String articleTitle;
    private List<QuestionDTO> questions;
    private LocalDateTime generatedAt;
    private Integer totalQuestions;
    private String status;
    private String errorMessage;
    
    public static QuizDTO fromEntity(Quiz quiz) {
        QuizDTO dto = new QuizDTO();
        dto.setId(quiz.getId());
        dto.setArticleId(quiz.getArticle().getId());
        dto.setArticleTitle(quiz.getArticle().getTitle());
        dto.setGeneratedAt(quiz.getGeneratedAt());
        dto.setTotalQuestions(quiz.getTotalQuestions());
        dto.setStatus(quiz.getStatus().name());
        dto.setErrorMessage(quiz.getErrorMessage());
        
        if (quiz.getQuestions() != null) {
            dto.setQuestions(
                quiz.getQuestions().stream()
                    .map(QuestionDTO::fromEntity)
                    .collect(Collectors.toList())
            );
        }
        
        return dto;
    }
}
