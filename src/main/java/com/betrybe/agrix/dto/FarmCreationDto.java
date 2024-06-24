package com.betrybe.agrix.dto;

import com.betrybe.agrix.entity.Farm;

/**
 * Data Transfer Object for creating a Farm.
 */
public record FarmCreationDto(String name, Double size) {

  /**
   * Converts this DTO to a Farm entity.
   *
   * @return a Farm entity with the same name and size as this DTO
   */
  public Farm toEntity() {
    return new Farm(name, size);
  }
}
