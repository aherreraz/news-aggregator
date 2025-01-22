package com.aherreraz.javanews.models.dto;

import com.aherreraz.javanews.models.entity.Article;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Paginated response containing articles")
public class PaginatedArticleResponse extends PaginatedResponse<Article> {
    public PaginatedArticleResponse() {
        super();
    }
}
