package com.aherreraz.javanews.models.dto;

import com.aherreraz.javanews.models.dto.search.SortTerm;
import com.aherreraz.javanews.models.dto.search.StringSearchTerm;
import com.fasterxml.jackson.annotation.JsonIgnore;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Schema;
import java.util.ArrayList;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Request payload for searching and sorting articles")
public class ArticleSearchRequest {
    @Builder.Default
    @ArraySchema(
            arraySchema = @Schema(description = "List of filter conditions"),
            schema = @Schema(implementation = StringSearchTerm.class))
    private List<StringSearchTerm<ArticleSearchField>> stringFilterFields = new ArrayList<>();

    @Builder.Default
    @ArraySchema(
            arraySchema = @Schema(description = "List of sorting criteria"),
            schema = @Schema(implementation = SortTerm.class))
    private List<SortTerm<ArticleSortField>> sortFields = new ArrayList<>();

    @Schema(description = "Page number for the results", example = "0")
    private int pageNumber;

    @JsonIgnore
    public Pageable getPageable() {
        List<Sort.Order> sortOrder = sortFields.stream()
                .map(sortField -> new Sort.Order(
                        sortField.getDirection(), sortField.getField().getFieldName()))
                .toList();

        Sort sortCriteria = sortOrder.isEmpty() ? Sort.unsorted() : Sort.by(sortOrder);
        return PageRequest.of(this.pageNumber, 5, sortCriteria);
    }
}
