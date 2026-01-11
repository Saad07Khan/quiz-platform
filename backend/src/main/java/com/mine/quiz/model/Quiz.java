package com.mine.quiz.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.fasterxml.jackson.annotation.JsonIgnore;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "quizzes")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Quiz {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @OneToOne
    @JoinColumn(name = "article_id", nullable = false)
    @JsonIgnore
    private Article article;
    
    @OneToMany(mappedBy = "quiz", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    @OrderBy("orderNumber ASC")
    private List<Question> questions = new ArrayList<>();
    
    @Column(name = "generated_at")
    private LocalDateTime generatedAt;
    
    @Column(name = "total_questions")
    private Integer totalQuestions;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    private QuizStatus status = QuizStatus.PENDING;
    
    @Column(name = "error_message", length = 1000)
    private String errorMessage;
    
    @PrePersist
    protected void onCreate() {
        if (generatedAt == null) {
            generatedAt = LocalDateTime.now();
        }
        if (totalQuestions == null && questions != null) {
            totalQuestions = questions.size();
        }
    }
    
    public enum QuizStatus {
        PENDING,
        GENERATING,
        COMPLETED,
        FAILED
    }
}
