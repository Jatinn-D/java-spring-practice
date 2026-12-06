package com.example.demo.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.entity.Article;

public interface ArticleRepository extends JpaRepository<Article, Long> {
}