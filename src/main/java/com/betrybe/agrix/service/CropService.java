package com.betrybe.agrix.service;

import com.betrybe.agrix.dto.CropDto;
import com.betrybe.agrix.entity.Crop;
import com.betrybe.agrix.entity.Fertilizer;
import com.betrybe.agrix.exception.CropNotFoundException;
import com.betrybe.agrix.exception.FertilizerNotFoundException;
import com.betrybe.agrix.repository.CropRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;

/**
 * Service class for managing Crop operations.
 */
@Service
public class CropService {

  @Autowired
  private CropRepository cropRepository;

  @Autowired
  private FertilizerService fertilizerService;

  /**
   * Retrieves all crops.
   *
   * @return List of all crops.
   */
  public List<CropDto> findAll() {
    return cropRepository.findAll().stream()
        .map(CropDto::fromEntity)
        .toList();
  }

  /**
   * Finds a crop by its ID.
   *
   * @param id the crop ID
   * @return the Crop entity
   * @throws CropNotFoundException if the crop is not found
   */
  public Crop findById(Integer id) throws CropNotFoundException {
    return cropRepository.findById(id)
        .orElseThrow(CropNotFoundException::new);
  }

  /**
   * Searches crops by date range.
   *
   * @param start the start date
   * @param end   the end date
   * @return List of CropDto matching the date range
   */
  public List<CropDto> findByDate(String start, String end) {
    LocalDate startDate = LocalDate.parse(start);
    LocalDate endDate = LocalDate.parse(end);

    return cropRepository.findAll().stream()
        .filter(crop -> crop.getHarvestDate().isAfter(startDate)
            && crop.getHarvestDate().isBefore(endDate))
        .map(CropDto::fromEntity)
        .toList();
  }

  /**
   * Associates a fertilizer with a crop.
   *
   * @param cropId       the crop ID
   * @param fertilizerId the fertilizer ID
   * @throws CropNotFoundException       if the crop is not found
   * @throws FertilizerNotFoundException if the fertilizer is not found
   */
  public void addFertilizerToCrop(Integer cropId, Integer fertilizerId)
      throws CropNotFoundException, FertilizerNotFoundException {
    Crop crop = findById(cropId);
    Fertilizer fertilizer = fertilizerService.getFertilizerById(fertilizerId);
    crop.getFertilizer().add(fertilizer);
    cropRepository.save(crop);
  }

  /**
   * Retrieves all fertilizers associated with a specific crop.
   *
   * @param cropId the crop ID
   * @return Set of Fertilizer entities
   * @throws CropNotFoundException if the crop is not found
   */
  public Set<Fertilizer> getAllFertilizersByCropId(Integer cropId) throws CropNotFoundException {
    Crop crop = findById(cropId);
    return crop.getFertilizer();
  }
}
