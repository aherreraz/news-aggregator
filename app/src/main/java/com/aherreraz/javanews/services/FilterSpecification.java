package com.aherreraz.javanews.services;

import com.aherreraz.javanews.models.dto.search.FieldEnum;
import com.aherreraz.javanews.models.dto.search.SearchableField;
import com.aherreraz.javanews.models.dto.search.StringSearchTerm;
import jakarta.persistence.criteria.Predicate;
import java.util.List;
import java.util.stream.Stream;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

@Service
public class FilterSpecification<T> {
    public <U extends FieldEnum & SearchableField<T>> Specification<T> getSearchSpecification(
            List<StringSearchTerm<U>> searchTerms) {
        return (root, query, criteriaBuilder) -> {
            Stream<Predicate> predicates = Stream.concat(
                            Stream.of(isNotDeleted()), searchTerms.stream().map(term -> term.getField()
                                    .getSearchSpecification()
                                    .apply(term.getField().getFieldName(), term.getValue())))
                    .map(specification -> specification.toPredicate(root, query, criteriaBuilder));

            return criteriaBuilder.and(predicates.toList().toArray(new Predicate[0]));
        };
    }

    private Specification<T> isNotDeleted() {
        return (root, query, cb) -> cb.isFalse(root.get("deleted"));
    }
}
