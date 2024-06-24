package com.betrybe.agrix.dto;

import com.betrybe.agrix.entity.Crop;
import java.time.LocalDate;
import java.util.Date;

/**
 * Data Transfer Object for creating a Crop.
 */
public record CropCreationDto(String name, Double plantedArea,
                              LocalDate plantedDate, LocalDate harvestDate) {

  /**
   * Converts this DTO to a Crop entity.
   *
   * @return a Crop entity with the same name and planted area as this DTO
   */
  public Crop toEntity() {
    return new Crop(name, plantedArea, plantedDate, harvestDate);
  }
}