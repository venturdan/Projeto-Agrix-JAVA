package com.betrybe.agrix.dto;

import com.betrybe.agrix.entity.Farm;

/**
 * Data Transfer Object for representing a Farm.
 */
public record FarmDto(Long id, String name, Double size) {

  /**
   * Converts a Farm entity to a FarmDto.
   *
   * @param farm the Farm entity to convert
   * @return a FarmDto object with data from the given Farm entity
   */
  public static FarmDto fromEntity(Farm farm) {
    return new FarmDto(
        farm.getId(),
        farm.getName(),
        farm.getSize()
    );
  }
}
