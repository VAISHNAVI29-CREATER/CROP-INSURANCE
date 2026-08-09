package com.examly.springapp.exception;

/**
 * Thrown when a crop insurance name field contains non-alphabetic characters or digits.
 */
public class InvalidNameException extends RuntimeException {
    public InvalidNameException(String message) {
        super(message);
    }
}
