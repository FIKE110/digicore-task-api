package com.fortune.digicore_task_api.exception;

public class DuplicateEmailException extends RuntimeException {
    public DuplicateEmailException(String email) {
        super("A user with email '" + email + "' already exists");
    }
}