package com.research.excepion;

public class DuplicateIdException extends RuntimeException {
  public DuplicateIdException(String message) {
    super(message);
  }
}
