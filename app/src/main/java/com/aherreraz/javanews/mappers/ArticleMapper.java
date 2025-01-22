package com.aherreraz.javanews.mappers;

import com.aherreraz.javanews.models.dto.AlgoliaHit;
import com.aherreraz.javanews.models.entity.Article;
import java.time.LocalDateTime;
import java.time.Month;
import java.time.ZonedDateTime;
import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(
        componentModel = "spring",
        unmappedSourcePolicy = ReportingPolicy.ERROR,
        unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface ArticleMapper extends BasePageMapper<Article> {
    @Mapping(target = "id", source = "objectID")
    @Mapping(target = "deleted", constant = "false")
    @Mapping(target = "createdAtMonth", source = "createdAt")
    Article toEntity(AlgoliaHit algoliaHit);

    List<Article> toEntityList(List<AlgoliaHit> algoliaHits);

    default LocalDateTime toLocalDate(ZonedDateTime date) {
        return date.toLocalDateTime();
    }

    default Month toMonth(ZonedDateTime date) {
        return date.toLocalDateTime().getMonth();
    }
}
