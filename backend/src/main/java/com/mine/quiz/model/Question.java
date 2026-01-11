package com.mine.quiz.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "questions")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Question {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "quiz_id", nullable = false)
    @JsonIgnore
    private Quiz quiz;
    
    @Column(name = "question_text", columnDefinition = "TEXT", nullable = false)
    private String questionText;
    
    @Column(name = "option_a", length = 500, nullable = false)
    private String optionA;
    
    @Column(name = "option_b", length = 500, nullable = false)
    private String optionB;
    
    @Column(name = "option_c", length = 500, nullable = false)
    private String optionC;
    
    @Column(name = "option_d", length = 500, nullable = false)
    private String optionD;
    
    @Column(name = "correct_answer", length = 1, nullable = false)
    private String correctAnswer; // A, B, C, or D
    
    @Column(columnDefinition = "TEXT")
    private String explanation;
    
    @Column(name = "order_number", nullable = false)
    private Integer orderNumber;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "difficulty")
    private Difficulty difficulty = Difficulty.MEDIUM;
    
    public enum Difficulty {
        EASY, MEDIUM, HARD
    }
}
