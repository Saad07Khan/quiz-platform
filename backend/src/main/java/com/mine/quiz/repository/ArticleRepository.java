package com.mine.quiz.repository;

import com.mine.quiz.model.Article;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ArticleRepository extends JpaRepository<Article, Long> {
    List<Article> findAllByOrderByPublishedAtDesc();
    List<Article> findByTitleContainingIgnoreCase(String title);
}
