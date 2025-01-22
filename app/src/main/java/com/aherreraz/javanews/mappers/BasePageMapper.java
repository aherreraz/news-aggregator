package com.aherreraz.javanews.mappers;

import com.aherreraz.javanews.models.dto.PaginatedResponse;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapping;
import org.springframework.data.domain.Page;

public interface BasePageMapper<T> {
    @Mapping(source = "content", target = "results")
    @Mapping(source = "number", target = "pageNumber")
    @Mapping(source = "size", target = "pageSize")
    @Mapping(source = "totalElements", target = "totalElements")
    @Mapping(source = "totalPages", target = "totalPages")
    @BeanMapping(ignoreUnmappedSourceProperties = {"empty", "numberOfElements", "sort", "first", "last", "pageable"})
    PaginatedResponse<T> toDto(Page<T> page);
}
