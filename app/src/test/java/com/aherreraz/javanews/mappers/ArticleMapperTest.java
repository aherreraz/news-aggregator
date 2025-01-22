package com.aherreraz.javanews.mappers;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

import com.aherreraz.javanews.models.dto.AlgoliaHit;
import com.aherreraz.javanews.models.entity.Article;
import java.time.LocalDateTime;
import java.time.Month;
import java.time.ZonedDateTime;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Mapper | Article")
class ArticleMapperTest {
    private final ArticleMapper articleMapper = new ArticleMapperImpl();

    @Test
    @DisplayName("Should convert AlgoliaHit to Article")
    void shouldConvertAlgoliaHitToArticle() {
        AlgoliaHit algoliaHit = new AlgoliaHit(
                "id",
                "title",
                "url",
                "user",
                "content",
                ZonedDateTime.parse("2025-01-21T21:56:04Z"),
                List.of("story", "author_user"));

        Article actual = articleMapper.toEntity(algoliaHit);
        Article expected = new Article(
                "id",
                "title",
                "content",
                "url",
                "user",
                LocalDateTime.parse("2025-01-21T21:56:04"),
                Month.JANUARY,
                false,
                List.of("story", "author_user"));

        assertThat(actual).usingRecursiveComparison().ignoringCollectionOrder().isEqualTo(expected);
    }
}
