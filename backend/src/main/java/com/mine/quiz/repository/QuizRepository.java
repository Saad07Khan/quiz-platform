package com.mine.quiz.repository;

import com.mine.quiz.model.Quiz;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface QuizRepository extends JpaRepository<Quiz, Long> {
    Optional<Quiz> findByArticleId(Long articleId);
    boolean existsByArticleId(Long articleId);
}
