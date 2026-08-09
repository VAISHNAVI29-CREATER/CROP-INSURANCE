package com.examly.springapp.exception;

/**
 * Thrown when a crop insurance record with the same unique identifier already exists.
 */
public class DuplicateClaimException extends RuntimeException {
    public DuplicateClaimException(String message) {
        super(message);
    }
}
