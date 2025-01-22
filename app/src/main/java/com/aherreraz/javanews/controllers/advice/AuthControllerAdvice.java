package com.aherreraz.javanews.controllers.advice;

import com.aherreraz.javanews.exceptions.DuplicateUsernameException;
import com.aherreraz.javanews.models.dto.ErrorMessage;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class AuthControllerAdvice {
    @ExceptionHandler(DuplicateUsernameException.class)
    @ResponseBody
    public ResponseEntity<ErrorMessage> handleDuplicateUsernameException(DuplicateUsernameException ex) {
        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(ErrorMessage.builder()
                        .code(HttpStatus.CONFLICT.value())
                        .errorMessages(List.of(ex.getMessage()))
                        .build());
    }
}
