package com.betrybe.agrix.service;

import com.betrybe.agrix.dto.FertilizerCreationDto;
import com.betrybe.agrix.dto.FertilizerDto;
import com.betrybe.agrix.entity.Fertilizer;
import com.betrybe.agrix.exception.FertilizerNotFoundException;
import com.betrybe.agrix.repository.FertilizerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Service class for handling operations related to Fertilizers.
 */
@Service
public class FertilizerService {

  private final FertilizerRepository fertilizerRepository;

  @Autowired
  public FertilizerService(FertilizerRepository fertilizerRepository) {
    this.fertilizerRepository = fertilizerRepository;
  }

  /**
   * Creates a new fertilizer.
   *
   * @param fertilizerCreationDto the DTO containing the details of the fertilizer to be created.
   * @return the created FertilizerDto.
   */
  public FertilizerDto createFertilizer(FertilizerCreationDto fertilizerCreationDto) {
    Fertilizer fertilizer = fertilizerCreationDto.toEntity();
    Fertilizer savedFertilizer = fertilizerRepository.save(fertilizer);
    return FertilizerDto.fromEntity(savedFertilizer);
  }

  /**
   * Retrieves all fertilizers.
   *
   * @return a list of all Fertilizer entities.
   */
  public List<Fertilizer> getAllFertilizers() {
    return fertilizerRepository.findAll();
  }

  /**
   * Retrieves a fertilizer by its ID.
   *
   * @param id the ID of the fertilizer to be retrieved.
   * @return the Fertilizer entity.
   * @throws FertilizerNotFoundException if no fertilizer is found with the given ID.
   */
  public Fertilizer getFertilizerById(Integer id) throws FertilizerNotFoundException {
    return fertilizerRepository.findById(id)
        .orElseThrow(FertilizerNotFoundException::new);
  }
}

