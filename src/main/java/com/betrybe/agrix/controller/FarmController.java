
package com.betrybe.agrix.controller;

import com.betrybe.agrix.dto.CropCreationDto;
import com.betrybe.agrix.dto.CropDto;
import com.betrybe.agrix.dto.FarmCreationDto;
import com.betrybe.agrix.dto.FarmDto;
import com.betrybe.agrix.entity.Crop;
import com.betrybe.agrix.entity.Farm;
import com.betrybe.agrix.exception.FarmNotFoundException;
import com.betrybe.agrix.service.FarmService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controller for handling farm-related HTTP requests.
 */
@RestController
@RequestMapping("/farms")
public class FarmController {

  private final FarmService farmService;

  @Autowired
  public FarmController(FarmService farmService) {
    this.farmService = farmService;
  }

  /**
   * Retrieves a farm by its ID.
   *
   * @param id the ID of the farm
   * @return the FarmDto object corresponding to the given ID
   * @throws FarmNotFoundException if the farm with the specified ID is not found
   */
  @GetMapping("/{id}")
  public FarmDto getFarmById(@PathVariable Long id) throws FarmNotFoundException {
    return FarmDto.fromEntity(farmService.findById(id));
  }

  /**
   * Retrieves a list of all farms.
   *
   * @return a list of FarmDto objects representing all farms
   */
  @GetMapping
  public List<FarmDto> getAllFarms() {
    List<Farm> allFarms = farmService.findAll();
    return allFarms.stream().map(FarmDto::fromEntity).toList();
  }

  /**
   * Creates a new farm.
   *
   * @param farmCreationDto data transfer object containing the details of the farm to be created
   * @return the created FarmDto object
   */
  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public FarmDto createFarm(@RequestBody FarmCreationDto farmCreationDto) {
    Farm newFarm = farmService.create(farmCreationDto.toEntity());
    return FarmDto.fromEntity(newFarm);
  }

  /**
   * Retrieves all crops associated with a specific farm by farm ID.
   *
   * @param farmId the ID of the farm
   * @return a list of CropDto objects representing all crops for the specified farm
   * @throws FarmNotFoundException if the farm with the specified ID is not found
   */
  @GetMapping("/{farmId}/crops")
  public List<CropDto> findAllCropsByFarmId(@PathVariable Long farmId)
      throws FarmNotFoundException {
    List<Crop> allCrops = farmService.findAllCropsByFarmId(farmId);
    return allCrops.stream().map(CropDto::fromEntity).toList();
  }

  /**
   * Creates a new crop for a specific farm by farm ID.
   *
   * @param farmId           the ID of the farm
   * @param cropCreationDto data transfer object containing the details of the crop to be created
   * @return the created CropDto object
   * @throws FarmNotFoundException if the farm with the specified ID is not found
   */
  @PostMapping("/{farmId}/crops")
  @ResponseStatus(HttpStatus.CREATED)
  public CropDto createCropByFarmId(@PathVariable Long farmId,
                                    @RequestBody CropCreationDto cropCreationDto)
      throws FarmNotFoundException {
    Crop newCrop = farmService.createCropByFarmId(farmId, cropCreationDto.toEntity());
    return CropDto.fromEntity(newCrop);
  }

}
