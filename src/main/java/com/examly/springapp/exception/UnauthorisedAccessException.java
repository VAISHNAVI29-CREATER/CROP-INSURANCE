package com.examly.springapp.exception;

/**
 * Thrown when a user accesses a resource outside their assigned role.
 */
public class UnauthorisedAccessException extends RuntimeException {
    public UnauthorisedAccessException(String message) {
        super(message);
    }
}
