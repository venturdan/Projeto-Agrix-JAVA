package com.betrybe.agrix.dto;

import com.betrybe.agrix.entity.Crop;

import java.time.LocalDate;

/**
 * Data Transfer Object for representing a Crop.
 */
public record CropDto(Integer id, Long farmId, String name, Double plantedArea,
                      LocalDate plantedDate, LocalDate harvestDate) {

  /**
   * Converts a Crop entity to a CropDto.
   *
   * @param crop the Crop entity to convert
   * @return a CropDto object with data from the given Crop entity
   */
  public static CropDto fromEntity(Crop crop) {
    return new CropDto(
        crop.getId(),
        crop.getFarm().getId(),
        crop.getName(),
        crop.getPlantedArea(),
        crop.getPlantedDate(),
        crop.getHarvestDate()
    );
  }
}
