package com.mine.quiz.controller;

import com.mine.quiz.dto.QuizDTO;
import com.mine.quiz.dto.QuizResultDTO;
import com.mine.quiz.service.QuizService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/articles/{articleId}/quiz")
@CrossOrigin(origins = "${cors.allowed.origins}")
public class QuizController {
    
    private static final Logger logger = LoggerFactory.getLogger(QuizController.class);
    
    private final QuizService quizService;
    
    public QuizController(QuizService quizService) {
        this.quizService = quizService;
    }
    
    /**
     * Get existing quiz for an article
     */
    @GetMapping
    public ResponseEntity<QuizDTO> getQuiz(@PathVariable Long articleId) {
        logger.info("GET /api/articles/{}/quiz - Fetching quiz", articleId);
        
        Optional<QuizDTO> quiz = quizService.getQuizByArticleId(articleId);
        
        if (quiz.isPresent()) {
            return ResponseEntity.ok(quiz.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    
    /**
     * Generate a new quiz for an article
     */
    @PostMapping("/generate")
    public ResponseEntity<QuizDTO> generateQuiz(@PathVariable Long articleId) {
        logger.info("POST /api/articles/{}/quiz/generate - Generating quiz", articleId);
        
        try {
            QuizDTO quiz = quizService.generateQuizSync(articleId);
            return ResponseEntity.ok(quiz);
        } catch (RuntimeException e) {
            logger.error("Failed to generate quiz for article: {}", articleId, e);
            
            if (e.getMessage().contains("not found")) {
                return ResponseEntity.notFound().build();
            }
            
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(null);
        }
    }
    
    /**
     * Submit quiz answers and get results
     */
    @PostMapping("/submit")
    public ResponseEntity<?> submitQuiz(
            @PathVariable Long articleId,
            @RequestBody Map<Long, String> answers) {
        
        logger.info("POST /api/articles/{}/quiz/submit - Submitting quiz with {} answers", 
            articleId, answers.size());
        
        try {
            QuizResultDTO result = quizService.evaluateQuiz(articleId, answers);
            return ResponseEntity.ok(result);
        } catch (RuntimeException e) {
            logger.error("Failed to evaluate quiz for article: {}", articleId, e);
            
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(Map.of("error", e.getMessage()));
        }
    }
}
