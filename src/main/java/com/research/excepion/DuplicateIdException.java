package com.research.excepion;

public class DuplicateIdException extends RuntimeException {
    public DuplicateIdException(String message) {
        super(message);
    }

    public DuplicateIdException(String entity, int id) {
        super(String.format("%s with ID %d already exists", entity, id));
    }
}