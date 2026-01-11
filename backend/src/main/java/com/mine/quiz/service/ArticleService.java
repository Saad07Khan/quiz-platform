package com.mine.quiz.service;

import com.mine.quiz.dto.ArticleDTO;
import com.mine.quiz.model.Article;
import com.mine.quiz.repository.ArticleRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ArticleService {
    
    private static final Logger logger = LoggerFactory.getLogger(ArticleService.class);
    
    private final ArticleRepository articleRepository;
    
    public ArticleService(ArticleRepository articleRepository) {
        this.articleRepository = articleRepository;
    }
    
    @Transactional(readOnly = true)
    public List<ArticleDTO> getAllArticles() {
        logger.info("Fetching all articles");
        return articleRepository.findAllByOrderByPublishedAtDesc()
            .stream()
            .map(ArticleDTO::fromEntity)
            .collect(Collectors.toList());
    }
    
    @Transactional(readOnly = true)
    public ArticleDTO getArticleById(Long id) {
        logger.info("Fetching article by id: {}", id);
        return articleRepository.findById(id)
            .map(ArticleDTO::fromEntity)
            .orElseThrow(() -> new RuntimeException("Article not found: " + id));
    }
    
    @Transactional
    public ArticleDTO createArticle(Article article) {
        logger.info("Creating new article: {}", article.getTitle());
        Article saved = articleRepository.save(article);
        return ArticleDTO.fromEntity(saved);
    }
}
