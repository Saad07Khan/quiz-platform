package com.mine.quiz.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.mine.quiz.model.Article;
import com.mine.quiz.model.Question;
import com.mine.quiz.model.Quiz;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class QuizGenerationService {
    
    private static final Logger logger = LoggerFactory.getLogger(QuizGenerationService.class);
    
    @Value("${gemini.api.key}")
    private String apiKey;
    
    @Value("${gemini.api.url}")
    private String apiUrl;
    
    private final WebClient webClient;
    private final ObjectMapper objectMapper;
    
    public QuizGenerationService(WebClient.Builder webClientBuilder, ObjectMapper objectMapper) {
        this.webClient = webClientBuilder.build();
        this.objectMapper = objectMapper;
    }
    
    public Quiz generateQuiz(Article article) throws Exception {
        logger.info("Starting quiz generation for article: {}", article.getId());
        
        String prompt = buildPrompt(article);
        String jsonResponse = callGeminiAPI(prompt);
        Quiz quiz = parseQuizResponse(jsonResponse, article);
        
        logger.info("Successfully generated quiz with {} questions", quiz.getQuestions().size());
        return quiz;
    }
    
    private String buildPrompt(Article article) {
        // Truncate content if too long (Gemini has token limits)
        String content = article.getContent();
        if (content.length() > 8000) {
            content = content.substring(0, 8000) + "...";
        }
        
        return String.format("""
            Based on the following article, generate exactly 15 multiple-choice questions.
            
            Article Title: %s
            Article Content: %s
            
            Create questions that test understanding of:
            - Main concepts and arguments (5 questions)
            - Specific facts and examples (5 questions)
            - Analysis and application (5 questions)
            
            Return your response as a JSON array with this EXACT structure (no markdown, no code blocks):
            [
              {
                "question": "What is the Resource Curse?",
                "options": {
                  "A": "First option",
                  "B": "Second option",
                  "C": "Third option",
                  "D": "Fourth option"
                },
                "correctAnswer": "A",
                "explanation": "Brief explanation",
                "difficulty": "MEDIUM"
              }
            ]
            
            Guidelines:
            - Questions should be clear and specific
            - All options should be plausible
            - Explanations should reference the article
            - Mix difficulty: 5 EASY, 7 MEDIUM, 3 HARD
            - Difficulty values must be exactly: EASY, MEDIUM, or HARD
            
            Return ONLY the JSON array, nothing else. No markdown formatting.
            """, article.getTitle(), content);
    }
    
    private String callGeminiAPI(String prompt) throws Exception {
        try {
            Map<String, Object> requestBody = Map.of(
                "contents", List.of(
                    Map.of("parts", List.of(
                        Map.of("text", prompt)
                    ))
                )
            );
            
            String fullUrl = apiUrl + "?key=" + apiKey;
            
            logger.debug("Calling Gemini API at: {}", apiUrl);
            
            String response = webClient.post()
                .uri(fullUrl)
                .header("Content-Type", "application/json")
                .bodyValue(requestBody)
                .retrieve()
                .bodyToMono(String.class)
                .block();
            
            logger.debug("Received response from Gemini API");
            
            // Parse Gemini response structure
            JsonNode root = objectMapper.readTree(response);
            JsonNode candidates = root.path("candidates");
            
            if (candidates.isEmpty()) {
                throw new Exception("No candidates in Gemini response");
            }
            
            String text = candidates.get(0)
                .path("content")
                .path("parts")
                .get(0)
                .path("text")
                .asText();
            
            logger.debug("Extracted text from Gemini response");
            return text;
            
        } catch (WebClientResponseException e) {
            logger.error("Gemini API error: {} - {}", e.getStatusCode(), e.getResponseBodyAsString());
            throw new Exception("Gemini API request failed: " + e.getMessage(), e);
        } catch (Exception e) {
            logger.error("Error calling Gemini API", e);
            throw new Exception("Failed to generate quiz: " + e.getMessage(), e);
        }
    }
    
    private Quiz parseQuizResponse(String jsonResponse, Article article) throws Exception {
        try {
            // Clean the response - remove markdown code blocks if present
            String cleaned = jsonResponse.trim();
            if (cleaned.startsWith("```json")) {
                cleaned = cleaned.substring(7);
            }
            if (cleaned.startsWith("```")) {
                cleaned = cleaned.substring(3);
            }
            if (cleaned.endsWith("```")) {
                cleaned = cleaned.substring(0, cleaned.length() - 3);
            }
            cleaned = cleaned.trim();
            
            logger.debug("Parsing quiz response");
            
            JsonNode questionsArray = objectMapper.readTree(cleaned);
            
            if (!questionsArray.isArray()) {
                throw new Exception("Expected JSON array of questions");
            }
            
            Quiz quiz = new Quiz();
            quiz.setArticle(article);
            quiz.setGeneratedAt(LocalDateTime.now());
            quiz.setQuestions(new ArrayList<>());
            quiz.setStatus(Quiz.QuizStatus.COMPLETED);
            
            int order = 1;
            for (JsonNode questionNode : questionsArray) {
                Question question = new Question();
                question.setQuiz(quiz);
                question.setQuestionText(questionNode.get("question").asText());
                
                JsonNode options = questionNode.get("options");
                question.setOptionA(options.get("A").asText());
                question.setOptionB(options.get("B").asText());
                question.setOptionC(options.get("C").asText());
                question.setOptionD(options.get("D").asText());
                
                question.setCorrectAnswer(questionNode.get("correctAnswer").asText().toUpperCase());
                question.setExplanation(questionNode.get("explanation").asText());
                question.setOrderNumber(order++);
                
                // Parse difficulty
                String difficultyStr = questionNode.has("difficulty") ? 
                    questionNode.get("difficulty").asText().toUpperCase() : "MEDIUM";
                
                try {
                    question.setDifficulty(Question.Difficulty.valueOf(difficultyStr));
                } catch (IllegalArgumentException e) {
                    question.setDifficulty(Question.Difficulty.MEDIUM);
                }
                
                quiz.getQuestions().add(question);
            }
            
            quiz.setTotalQuestions(quiz.getQuestions().size());
            logger.info("Parsed {} questions from response", quiz.getTotalQuestions());
            
            return quiz;
            
        } catch (Exception e) {
            logger.error("Error parsing quiz response", e);
            throw new Exception("Failed to parse quiz: " + e.getMessage(), e);
        }
    }
}
