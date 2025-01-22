package com.aherreraz.javanews.repositories;

import com.aherreraz.javanews.models.entity.Article;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface ArticleRepository extends JpaRepository<Article, String>, JpaSpecificationExecutor<Article> {
    Optional<Article> findByIdAndDeleted(String id, boolean deleted);
}
