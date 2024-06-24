package com.betrybe.agrix.service;

import com.betrybe.agrix.entity.Crop;
import com.betrybe.agrix.entity.Farm;
import com.betrybe.agrix.exception.FarmNotFoundException;
import com.betrybe.agrix.repository.CropRepository;
import com.betrybe.agrix.repository.FarmRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Service class for managing Farm operations.
 */
@Service
public class FarmService {

  private final FarmRepository farmRepository;
  private final CropRepository cropRepository;

  @Autowired
  public FarmService(FarmRepository farmRepository, CropRepository cropRepository) {
    this.farmRepository = farmRepository;
    this.cropRepository = cropRepository;
  }

  /**
   * Retrieves all farms.
   *
   * @return List of all farms.
   */
  public List<Farm> findAll() {
    return farmRepository.findAll();
  }

  /**
   * Creates a new farm.
   *
   * @param farm The farm to be created.
   * @return The created farm.
   */
  public Farm create(Farm farm) {
    return farmRepository.save(farm);
  }

  /**
   * Retrieves a farm by its ID.
   *
   * @param id The ID of the farm to retrieve.
   * @return The farm with the given ID.
   * @throws FarmNotFoundException if the farm with the given ID does not exist.
   */
  public Farm findById(Long id) throws FarmNotFoundException {
    return farmRepository.findById(id)
        .orElseThrow(FarmNotFoundException::new);
  }

  /**
   * Retrieves all crops belonging to a farm.
   *
   * @param farmId The ID of the farm.
   * @return List of crops belonging to the farm.
   * @throws FarmNotFoundException if the farm with the given ID does not exist.
   */
  public List<Crop> findAllCropsByFarmId(Long farmId) throws FarmNotFoundException {
    Farm farm = findById(farmId);

    return cropRepository.findAll().stream()
        .filter(crop -> farmId.equals(crop.getFarm().getId()))
        .toList();
  }

  /**
   * Creates a new crop associated with a farm.
   *
   * @param farmId The ID of the farm.
   * @param crop   The crop to be created.
   * @return The created crop.
   * @throws FarmNotFoundException if the farm with the given ID does not exist.
   */
  public Crop createCropByFarmId(Long farmId, Crop crop) throws FarmNotFoundException {
    Farm farm = findById(farmId);
    crop.setFarm(farm);
    return cropRepository.save(crop);
  }

  /**
   * Updates a farm.
   *
   * @param id   The ID of the farm to update.
   * @param farm The updated farm data.
   * @return The updated farm.
   * @throws FarmNotFoundException if the farm with the given ID does not exist.
   */
  public Farm update(Long id, Farm farm) throws FarmNotFoundException {
    Farm farmFromDb = findById(id);
    farmFromDb.setName(farm.getName());
    farmFromDb.setSize(farm.getSize());
    return farmRepository.save(farmFromDb);
  }

  /**
   * Deletes a farm by its ID.
   *
   * @param id The ID of the farm to delete.
   * @return The deleted farm.
   * @throws FarmNotFoundException if the farm with the given ID does not exist.
   */
  public Farm deleteById(Long id) throws FarmNotFoundException {
    Farm farm = findById(id);
    farmRepository.deleteById(id);
    return farm;
  }
}
