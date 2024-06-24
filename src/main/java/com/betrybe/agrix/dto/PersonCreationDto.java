package com.betrybe.agrix.dto;

import com.betrybe.agrix.ebytr.staff.entity.Person;
import com.betrybe.agrix.ebytr.staff.security.Role;

/**
 * Data Transfer Object for creating a Person.
 */
public record PersonCreationDto(String username, String password, Role role) {

  /**
   * Converts this DTO to a Person entity.
   *
   * @return a Person entity
   */
  public Person toEntity() {
    Person person = new Person();
    person.setUsername(username);
    person.setPassword(password);
    person.setRole(role);
    return person;
  }
}
