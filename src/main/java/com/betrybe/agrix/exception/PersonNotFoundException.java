package com.betrybe.agrix.exception;

/**
 * Exception Person Not Found.
 */
public class PersonNotFoundException extends RuntimeException {

  public PersonNotFoundException() {
    super("Pessoa não encontrada!");
  }

}
