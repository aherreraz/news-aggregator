package com.aherreraz.javanews.services;

import static java.util.Collections.emptyList;
import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.aherreraz.javanews.clients.AlgoliaClient;
import com.aherreraz.javanews.exceptions.ArticleNotFoundException;
import com.aherreraz.javanews.mappers.ArticleMapper;
import com.aherreraz.javanews.mappers.ArticleMapperImpl;
import com.aherreraz.javanews.models.dto.AlgoliaHit;
import com.aherreraz.javanews.models.dto.AlgoliaResponse;
import com.aherreraz.javanews.models.dto.ArticleSearchField;
import com.aherreraz.javanews.models.dto.ArticleSearchRequest;
import com.aherreraz.javanews.models.dto.ArticleSortField;
import com.aherreraz.javanews.models.dto.PaginatedResponse;
import com.aherreraz.javanews.models.dto.search.SortTerm;
import com.aherreraz.javanews.models.dto.search.StringSearchTerm;
import com.aherreraz.javanews.models.entity.Article;
import com.aherreraz.javanews.repositories.ArticleRepository;
import java.time.LocalDateTime;
import java.time.Month;
import java.time.ZonedDateTime;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;

@ExtendWith(MockitoExtension.class)
@DisplayName("Service | Article")
class ArticleServiceTest {
    @Spy
    private final ArticleMapper articleMapper = new ArticleMapperImpl();

    @Spy
    private final FilterSpecification<Article> filterSpecification = new FilterSpecification<>();

    @Mock
    private ArticleRepository repository;

    @Mock
    private AlgoliaClient client;

    @InjectMocks
    private ArticleService service;

    @Nested
    @DisplayName("Fetch Articles")
    class FetchArticleTest {
        @Test
        @DisplayName("Should fetch articles and persist them")
        void success() {
            AlgoliaHit algoliaHit = new AlgoliaHit(
                    "id",
                    "title",
                    "url",
                    "user",
                    "content",
                    ZonedDateTime.parse("2025-01-21T21:56:04Z"),
                    List.of("story", "author_user"));
            AlgoliaResponse algoliaResponse = new AlgoliaResponse(List.of(algoliaHit));
            when(client.fetchJavaNews()).thenReturn(algoliaResponse);
            when(repository.findAllById(List.of("id"))).thenReturn(emptyList());

            service.fetchLatestArticles();

            @SuppressWarnings("unchecked")
            ArgumentCaptor<List<Article>> captor = ArgumentCaptor.forClass(List.class);
            verify(repository).saveAll(captor.capture());

            List<Article> actual = captor.getValue();
            List<Article> expected = List.of(new Article(
                    "id",
                    "title",
                    "content",
                    "url",
                    "user",
                    LocalDateTime.parse("2025-01-21T21:56:04"),
                    Month.JANUARY,
                    false,
                    List.of("story", "author_user")));

            assertThat(actual)
                    .usingRecursiveComparison()
                    .ignoringCollectionOrder()
                    .isEqualTo(expected);
        }

        @Test
        @DisplayName("Should not persist duplicate articles")
        void doNotPersistDuplicates() {
            AlgoliaHit algoliaHit = new AlgoliaHit(
                    "id",
                    "title",
                    "url",
                    "user",
                    "content",
                    ZonedDateTime.parse("2025-01-21T21:56:04Z"),
                    List.of("story", "author_user"));
            AlgoliaResponse algoliaResponse = new AlgoliaResponse(List.of(algoliaHit));
            when(client.fetchJavaNews()).thenReturn(algoliaResponse);

            List<Article> existing = List.of(new Article(
                    "id",
                    "title",
                    "content",
                    "url",
                    "user",
                    LocalDateTime.parse("2025-01-21T21:56:04"),
                    Month.JANUARY,
                    false,
                    List.of("story", "author_user")));
            when(repository.findAllById(List.of("id"))).thenReturn(existing);

            service.fetchLatestArticles();
            verify(repository).saveAll(emptyList());
        }
    }

    @Nested
    @DisplayName("Search Articles")
    class SearchArticleTest {
        @Test
        @DisplayName("Should search articles and return paged results")
        @SuppressWarnings("unchecked")
        void success() {
            ArticleSearchRequest searchRequest = ArticleSearchRequest.builder()
                    .stringFilterFields(List.of(
                            StringSearchTerm.<ArticleSearchField>builder()
                                    .field(ArticleSearchField.AUTHOR)
                                    .value("user")
                                    .build(),
                            StringSearchTerm.<ArticleSearchField>builder()
                                    .field(ArticleSearchField.TITLE)
                                    .value("title")
                                    .build(),
                            StringSearchTerm.<ArticleSearchField>builder()
                                    .field(ArticleSearchField.TAG)
                                    .value("story")
                                    .build(),
                            StringSearchTerm.<ArticleSearchField>builder()
                                    .field(ArticleSearchField.MONTH)
                                    .value("JANUARY")
                                    .build()))
                    .sortFields(List.of(SortTerm.<ArticleSortField>builder()
                            .field(ArticleSortField.AUTHOR)
                            .direction(Sort.Direction.ASC)
                            .build()))
                    .pageNumber(0)
                    .build();

            Pageable pageRequest = PageRequest.of(0, 5, Sort.by(Sort.Order.asc("author")));

            List<Article> expected = List.of(new Article(
                    "id",
                    "title",
                    "content",
                    "url",
                    "user",
                    LocalDateTime.parse("2025-01-21T21:56:04"),
                    Month.JANUARY,
                    false,
                    List.of("story", "author_user")));
            Page<Article> page = new PageImpl<>(expected, pageRequest, expected.size());
            when(repository.findAll(any(Specification.class), eq(pageRequest))).thenReturn(page);

            PaginatedResponse<Article> actual = service.searchArticles(searchRequest);
            assertThat(actual.getResults())
                    .usingRecursiveComparison()
                    .ignoringCollectionOrder()
                    .isEqualTo(expected);
        }
    }

    @Nested
    @DisplayName("Delete Article")
    class DeleteArticleTest {
        @Test
        @DisplayName("Should delete article")
        void success() {
            Article existing = Article.builder().id("id").deleted(false).build();
            when(repository.findByIdAndDeleted("id", false)).thenReturn(Optional.of(existing));

            service.deleteArticle("id");

            ArgumentCaptor<Article> captor = ArgumentCaptor.forClass(Article.class);
            verify(repository).save(captor.capture());

            Article actual = captor.getValue();
            Article expected = Article.builder().id("id").deleted(true).build();
            assertThat(actual).usingRecursiveComparison().isEqualTo(expected);
        }

        @Test
        @DisplayName("Should throw an exception if article is not found")
        void notFound() {
            assertThrows(ArticleNotFoundException.class, () -> {
                when(repository.findByIdAndDeleted("id", false)).thenReturn(Optional.empty());
                service.deleteArticle("id");
                verify(repository, times(0)).save(any());
            });
        }
    }
}
