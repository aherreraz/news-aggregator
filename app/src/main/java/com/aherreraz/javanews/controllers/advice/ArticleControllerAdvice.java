package com.aherreraz.javanews.controllers.advice;

import com.aherreraz.javanews.exceptions.ArticleNotFoundException;
import com.aherreraz.javanews.models.dto.ErrorMessage;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ArticleControllerAdvice {
    @ExceptionHandler(ArticleNotFoundException.class)
    public ResponseEntity<ErrorMessage> handleArticleNotFoundException(ArticleNotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(ErrorMessage.builder()
                        .code(HttpStatus.NOT_FOUND.value())
                        .errorMessages(List.of(ex.getMessage()))
                        .build());
    }
}
