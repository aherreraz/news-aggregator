package com.aherreraz.javanews.services;

import com.aherreraz.javanews.clients.AlgoliaClient;
import com.aherreraz.javanews.exceptions.ArticleNotFoundException;
import com.aherreraz.javanews.mappers.ArticleMapper;
import com.aherreraz.javanews.models.dto.AlgoliaResponse;
import com.aherreraz.javanews.models.dto.ArticleSearchRequest;
import com.aherreraz.javanews.models.dto.PaginatedResponse;
import com.aherreraz.javanews.models.entity.Article;
import com.aherreraz.javanews.repositories.ArticleRepository;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class ArticleService {
    private final AlgoliaClient client;
    private final ArticleMapper mapper;
    private final ArticleRepository repository;
    private final FilterSpecification<Article> filterSpecification;

    public void fetchLatestArticles() {
        AlgoliaResponse algoliaResponse = client.fetchJavaNews();
        List<Article> articles = mapper.toEntityList(algoliaResponse.hits());

        List<Article> existingArticles =
                repository.findAllById(articles.stream().map(Article::getId).toList());
        Set<String> existingIds = existingArticles.stream().map(Article::getId).collect(Collectors.toSet());

        List<Article> newArticles = articles.stream()
                .filter(article -> !existingIds.contains(article.getId()))
                .toList();

        log.info("Saving {} new articles", newArticles.size());

        repository.saveAll(newArticles);
    }

    public PaginatedResponse<Article> searchArticles(ArticleSearchRequest searchRequest) {
        Specification<Article> articleSpecification =
                filterSpecification.getSearchSpecification(searchRequest.getStringFilterFields());
        return mapper.toDto(repository.findAll(articleSpecification, searchRequest.getPageable()));
    }

    public void deleteArticle(String articleId) {
        repository
                .findByIdAndDeleted(articleId, false)
                .map(article -> {
                    article.setDeleted(true);
                    repository.save(article);
                    return article;
                })
                .orElseThrow(
                        () -> new ArticleNotFoundException(String.format("Article not found with id %s", articleId)));
    }
}
