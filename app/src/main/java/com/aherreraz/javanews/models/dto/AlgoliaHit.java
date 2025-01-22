package com.aherreraz.javanews.models.dto;

import com.fasterxml.jackson.annotation.JsonAlias;
import java.time.ZonedDateTime;
import java.util.List;

public record AlgoliaHit(
        String objectID,
        @JsonAlias({"title", "story_title"}) String title,
        @JsonAlias({"url", "story_url"}) String url,
        String author,
        @JsonAlias({"story_text", "comment_text"}) String content,
        @JsonAlias("created_at") ZonedDateTime createdAt,
        @JsonAlias("_tags") List<String> tags) {}
