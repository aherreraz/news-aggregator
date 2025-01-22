package com.aherreraz.javanews.util;

import com.aherreraz.javanews.models.entity.Article;
import org.springframework.data.jpa.domain.Specification;

public class ArticleSpecificationUtil {
    public static Specification<Article> equals(String field, String value) {
        return (root, query, cb) -> cb.equal(root.get(field), value);
    }

    public static Specification<Article> like(String field, String value) {
        return (root, query, cb) -> cb.like(root.get(field), "%" + value + "%");
    }

    public static Specification<Article> contains(String collectionField, String tag) {
        return (root, query, cb) -> cb.isMember(tag, root.get(collectionField));
    }
}
