package com.betrybe.agrix.dto;

import com.betrybe.agrix.entity.Person;

/**
 * The Person dto.
 */
public record PersonDto(
    Long id,
    String username,
    String role
) {

  /**
   * From person dto.
   *
   * @param person the person
   * @return the person dto
   */
  public static PersonDto fromEntity(Person person) {
    return new PersonDto(
        person.getId(),
        person.getUsername(),
        person.getRole()
    );
  }
}