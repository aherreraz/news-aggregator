package com.aherreraz.javanews.models.dto.search;

import java.util.function.BiFunction;
import org.springframework.data.jpa.domain.Specification;

public interface SearchableField<T> {
    /**
     * Search specification where (field, value) -> Specification
     *
     * @return Search Specification
     */
    BiFunction<String, String, Specification<T>> getSearchSpecification();
}
