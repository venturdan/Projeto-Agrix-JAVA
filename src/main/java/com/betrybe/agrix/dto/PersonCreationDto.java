package com.betrybe.agrix.dto;

import com.betrybe.agrix.entity.Person;

/**
 * The Person creation dto.
 */
public record PersonCreationDto(
    String username,
    String password,
    String role
) {

  /**
   * To entity person.
   *
   * @return the person
   */
  public Person toEntity() {
    return new Person(username, password, role);
  }
}