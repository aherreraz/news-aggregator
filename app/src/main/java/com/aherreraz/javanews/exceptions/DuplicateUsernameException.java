package com.aherreraz.javanews.exceptions;

public class DuplicateUsernameException extends RuntimeException {
    public DuplicateUsernameException(String msg) {
        super(msg);
    }
}
