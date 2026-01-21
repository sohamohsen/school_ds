package com.research.excepion;

public class NotFoundException extends RuntimeException {
    public NotFoundException(String message) {
        super(message);
    }

    public NotFoundException(String entity, int id) {
        super(String.format("%s with ID %d not found", entity, id));
    }
}