package com.example.ems.exception;

/**
 * Unchecked exception thrown when a requested resource cannot be found.
 */
public class ResourceNotFoundException extends RuntimeException {

    /** Creates an exception with the given detail message. */
    public ResourceNotFoundException(String message) {
        super(message);
    }
}
