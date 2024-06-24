package com.betrybe.agrix.dto;

import com.betrybe.agrix.ebytr.staff.entity.Person;
import com.betrybe.agrix.ebytr.staff.security.Role;

/**
 * Data Transfer Object representing a Person.
 */
public record PersonDto(Long id, String username, Role role) {

  /**
   * Creates a PersonDto from a Person entity.
   *
   * @param person the Person entity
   * @return a new PersonDto
   */
  public static PersonDto fromEntity(Person person) {
    return new PersonDto(person.getId(), person.getUsername(), person.getRole());
  }
}
