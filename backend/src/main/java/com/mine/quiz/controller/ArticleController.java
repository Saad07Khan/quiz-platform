package com.mine.quiz.controller;

import com.mine.quiz.dto.ArticleDTO;
import com.mine.quiz.service.ArticleService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/articles")
@CrossOrigin(origins = "${cors.allowed.origins}")
public class ArticleController {
    
    private static final Logger logger = LoggerFactory.getLogger(ArticleController.class);
    
    private final ArticleService articleService;
    
    public ArticleController(ArticleService articleService) {
        this.articleService = articleService;
    }
    
    @GetMapping
    public ResponseEntity<List<ArticleDTO>> getAllArticles() {
        logger.info("GET /api/articles - Fetching all articles");
        List<ArticleDTO> articles = articleService.getAllArticles();
        return ResponseEntity.ok(articles);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<ArticleDTO> getArticleById(@PathVariable Long id) {
        logger.info("GET /api/articles/{} - Fetching article", id);
        try {
            ArticleDTO article = articleService.getArticleById(id);
            return ResponseEntity.ok(article);
        } catch (RuntimeException e) {
            logger.error("Article not found: {}", id);
            return ResponseEntity.notFound().build();
        }
    }
}
