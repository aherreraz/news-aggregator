package com.aherreraz.javanews.controllers;

import com.aherreraz.javanews.models.dto.ArticleSearchRequest;
import com.aherreraz.javanews.models.dto.ErrorMessage;
import com.aherreraz.javanews.models.dto.PaginatedArticleResponse;
import com.aherreraz.javanews.models.dto.PaginatedResponse;
import com.aherreraz.javanews.models.entity.Article;
import com.aherreraz.javanews.services.ArticleService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/articles")
@Tag(name = "Articles")
public class ArticleController {
    private final ArticleService service;

    @PostMapping("/search")
    @Operation(
            summary = "Search articles",
            description = "Retrieve a paginated list of articles matching the search criteria.",
            security = {@SecurityRequirement(name = "bearer-key")},
            responses = {
                @ApiResponse(
                        responseCode = "200",
                        description = "Successful response with paginated articles",
                        content =
                                @Content(
                                        mediaType = "application/json",
                                        schema = @Schema(implementation = PaginatedArticleResponse.class))),
                @ApiResponse(
                        responseCode = "400",
                        description = "Invalid request body",
                        content =
                                @Content(
                                        mediaType = "application/json",
                                        schema = @Schema(implementation = ErrorMessage.class)))
            })
    public ResponseEntity<PaginatedResponse<Article>> searchArticles(@RequestBody ArticleSearchRequest searchRequest) {
        return ResponseEntity.ok(service.searchArticles(searchRequest));
    }

    @DeleteMapping("/{id}")
    @Operation(
            summary = "Delete an article",
            description = "Permanently delete an article",
            security = {@SecurityRequirement(name = "bearer-key")},
            responses = {
                @ApiResponse(responseCode = "204", description = "Article deleted"),
                @ApiResponse(
                        responseCode = "404",
                        description = "Article not found for given id",
                        content =
                                @Content(
                                        mediaType = "application/json",
                                        schema = @Schema(implementation = ErrorMessage.class)))
            })
    public ResponseEntity<Void> deleteArticle(@Parameter(description = "Article Id") @PathVariable String id) {
        service.deleteArticle(id);
        return ResponseEntity.noContent().build();
    }
}
