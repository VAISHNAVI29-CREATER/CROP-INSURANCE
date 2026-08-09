package com.examly.springapp.exception;

/**
 * Thrown when a crop insurance record cannot be found by the provided ID.
 */
public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String message) {
        super(message);
    }
}
