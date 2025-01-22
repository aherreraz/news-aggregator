package com.aherreraz.javanews.models.dto;

import com.aherreraz.javanews.models.dto.search.FieldEnum;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum ArticleSortField implements FieldEnum {
    AUTHOR("author"),
    TITLE("title");
    private final String fieldName;
}
