package com.betrybe.agrix.dto;

import com.betrybe.agrix.entity.Fertilizer;

/**
 * Class: Fertilizers Dto.
 */
public record FertilizerDto(Integer id, String name, String brand, String composition) {

  /**
   * Method: Constructor Fertilizers Dto.
   */
  public static FertilizerDto fromEntity(Fertilizer fertilizer) {
    return new FertilizerDto(
        fertilizer.getId(),
        fertilizer.getName(),
        fertilizer.getBrand(),
        fertilizer.getComposition()
    );
  }
}
