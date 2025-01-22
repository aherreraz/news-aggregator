package com.aherreraz.javanews.models.dto;

import com.aherreraz.javanews.models.dto.search.FieldEnum;
import com.aherreraz.javanews.models.dto.search.SearchableField;
import com.aherreraz.javanews.models.entity.Article;
import com.aherreraz.javanews.util.ArticleSpecificationUtil;
import java.util.function.BiFunction;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.domain.Specification;

@Getter
@RequiredArgsConstructor
public enum ArticleSearchField implements FieldEnum, SearchableField<Article> {
    AUTHOR("author", ArticleSpecificationUtil::equals),
    TITLE("title", ArticleSpecificationUtil::like),
    TAG("tags", ArticleSpecificationUtil::contains),
    MONTH("createdAtMonth", ArticleSpecificationUtil::equals);
    private final String fieldName;
    private final BiFunction<String, String, Specification<Article>> searchSpecification;
}
