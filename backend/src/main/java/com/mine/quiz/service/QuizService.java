package com.mine.quiz.service;

import com.mine.quiz.dto.QuizDTO;
import com.mine.quiz.dto.QuizResultDTO;
import com.mine.quiz.model.Article;
import com.mine.quiz.model.Question;
import com.mine.quiz.model.Quiz;
import com.mine.quiz.repository.ArticleRepository;
import com.mine.quiz.repository.QuizRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;

@Service
public class QuizService {
    
    private static final Logger logger = LoggerFactory.getLogger(QuizService.class);
    
    private final QuizRepository quizRepository;
    private final ArticleRepository articleRepository;
    private final QuizGenerationService quizGenerationService;
    
    public QuizService(QuizRepository quizRepository, 
                      ArticleRepository articleRepository,
                      QuizGenerationService quizGenerationService) {
        this.quizRepository = quizRepository;
        this.articleRepository = articleRepository;
        this.quizGenerationService = quizGenerationService;
    }
    
    /**
     * Get quiz for an article. If it doesn't exist, check if one is being generated.
     */
    @Transactional(readOnly = true)
    public Optional<QuizDTO> getQuizByArticleId(Long articleId) {
        logger.info("Fetching quiz for article: {}", articleId);
        
        return quizRepository.findByArticleId(articleId)
            .map(QuizDTO::fromEntity);
    }
    
    /**
     * Generate quiz asynchronously
     */
    @Async
    @Transactional
    public CompletableFuture<QuizDTO> generateQuizAsync(Long articleId) {
        logger.info("Starting async quiz generation for article: {}", articleId);
        
        Article article = articleRepository.findById(articleId)
            .orElseThrow(() -> new RuntimeException("Article not found: " + articleId));
        
        // Check if quiz already exists
        Optional<Quiz> existingQuiz = quizRepository.findByArticleId(articleId);
        if (existingQuiz.isPresent()) {
            logger.info("Quiz already exists for article: {}", articleId);
            return CompletableFuture.completedFuture(QuizDTO.fromEntity(existingQuiz.get()));
        }
        
        // Create quiz with GENERATING status
        Quiz quiz = new Quiz();
        quiz.setArticle(article);
        quiz.setStatus(Quiz.QuizStatus.GENERATING);
        quiz = quizRepository.save(quiz);
        
        try {
            // Generate quiz using AI
            Quiz generatedQuiz = quizGenerationService.generateQuiz(article);
            generatedQuiz.setId(quiz.getId());
            quiz = quizRepository.save(generatedQuiz);
            
            logger.info("Quiz generation completed for article: {}", articleId);
            return CompletableFuture.completedFuture(QuizDTO.fromEntity(quiz));
            
        } catch (Exception e) {
            logger.error("Quiz generation failed for article: {}", articleId, e);
            
            // Update quiz status to FAILED
            quiz.setStatus(Quiz.QuizStatus.FAILED);
            quiz.setErrorMessage(e.getMessage());
            quizRepository.save(quiz);
            
            throw new RuntimeException("Quiz generation failed: " + e.getMessage(), e);
        }
    }
    
    /**
     * Synchronous quiz generation (for immediate response)
     */
    @Transactional
    public QuizDTO generateQuizSync(Long articleId) {
        logger.info("Starting sync quiz generation for article: {}", articleId);
        
        Article article = articleRepository.findById(articleId)
            .orElseThrow(() -> new RuntimeException("Article not found: " + articleId));
        
        // Check if quiz already exists and is completed
        Optional<Quiz> existingQuiz = quizRepository.findByArticleId(articleId);
        if (existingQuiz.isPresent() && 
            existingQuiz.get().getStatus() == Quiz.QuizStatus.COMPLETED) {
            logger.info("Returning existing completed quiz for article: {}", articleId);
            return QuizDTO.fromEntity(existingQuiz.get());
        }
        
        Quiz quiz;
        if (existingQuiz.isPresent()) {
            quiz = existingQuiz.get();
        } else {
            quiz = new Quiz();
            quiz.setArticle(article);
        }
        
        quiz.setStatus(Quiz.QuizStatus.GENERATING);
        quiz = quizRepository.save(quiz);
        
        try {
            Quiz generatedQuiz = quizGenerationService.generateQuiz(article);
            generatedQuiz.setId(quiz.getId());
            quiz = quizRepository.save(generatedQuiz);
            
            logger.info("Sync quiz generation completed for article: {}", articleId);
            return QuizDTO.fromEntity(quiz);
            
        } catch (Exception e) {
            logger.error("Sync quiz generation failed for article: {}", articleId, e);
            
            quiz.setStatus(Quiz.QuizStatus.FAILED);
            quiz.setErrorMessage(e.getMessage());
            quizRepository.save(quiz);
            
            throw new RuntimeException("Quiz generation failed: " + e.getMessage(), e);
        }
    }
    
    /**
     * Evaluate quiz submission
     */
    @Transactional(readOnly = true)
    public QuizResultDTO evaluateQuiz(Long articleId, Map<Long, String> answers) {
        logger.info("Evaluating quiz for article: {} with {} answers", articleId, answers.size());
        
        Quiz quiz = quizRepository.findByArticleId(articleId)
            .orElseThrow(() -> new RuntimeException("Quiz not found for article: " + articleId));
        
        if (quiz.getStatus() != Quiz.QuizStatus.COMPLETED) {
            throw new RuntimeException("Quiz is not completed yet");
        }
        
        int correct = 0;
        int incorrect = 0;
        Map<Long, QuizResultDTO.QuestionResultDTO> questionResults = new HashMap<>();
        
        for (Question question : quiz.getQuestions()) {
            String userAnswer = answers.get(question.getId());
            boolean isCorrect = question.getCorrectAnswer().equalsIgnoreCase(userAnswer);
            
            if (isCorrect) {
                correct++;
            } else {
                incorrect++;
            }
            
            QuizResultDTO.QuestionResultDTO result = new QuizResultDTO.QuestionResultDTO(
                question.getId(),
                userAnswer,
                question.getCorrectAnswer(),
                isCorrect,
                question.getExplanation()
            );
            
            questionResults.put(question.getId(), result);
        }
        
        double scorePercentage = (correct * 100.0) / quiz.getTotalQuestions();
        
        QuizResultDTO resultDTO = new QuizResultDTO();
        resultDTO.setTotalQuestions(quiz.getTotalQuestions());
        resultDTO.setCorrectAnswers(correct);
        resultDTO.setIncorrectAnswers(incorrect);
        resultDTO.setScorePercentage(Math.round(scorePercentage * 100.0) / 100.0);
        resultDTO.setQuestionResults(questionResults);
        
        logger.info("Quiz evaluation completed. Score: {}%", scorePercentage);
        
        return resultDTO;
    }
}
