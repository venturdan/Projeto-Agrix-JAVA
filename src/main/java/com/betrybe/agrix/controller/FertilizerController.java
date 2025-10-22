package com.betrybe.agrix.controller;

import com.betrybe.agrix.dto.FertilizerCreationDto;
import com.betrybe.agrix.dto.FertilizerDto;
import com.betrybe.agrix.entity.Fertilizer;
import com.betrybe.agrix.exception.FertilizerNotFoundException;
import com.betrybe.agrix.service.FertilizerService;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.annotation.Secured;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Fertilizer Controller.
 */
@RestController
@RequestMapping("/fertilizers")
public class FertilizerController {

  private final FertilizerService fertilizerService;

  @Autowired
  public FertilizerController(FertilizerService fertilizerService) {
    this.fertilizerService = fertilizerService;
  }

  /**
   * Retrieves all fertilizers.
   *
   * @return ResponseEntity containing a list of FertilizerDto objects.
   */
  @Secured({"ROLE_ADMIN"})
  @GetMapping
  public ResponseEntity<List<FertilizerDto>> getAllFertilizers() {
    List<FertilizerDto> fertilizerDtos = fertilizerService.getAllFertilizers().stream()
        .map(FertilizerDto::fromEntity)
        .collect(Collectors.toList());
    return ResponseEntity.ok(fertilizerDtos);
  }

  /**
   * Retrieves a specific fertilizer by its ID.
   *
   * @param id the ID of the fertilizer to retrieve.
   * @return ResponseEntity containing the FertilizerDto object.
   */
  @GetMapping("/{id}")
  public ResponseEntity<FertilizerDto> getFertilizerById(@PathVariable Integer id)
      throws FertilizerNotFoundException {
    Fertilizer fertilizer = fertilizerService.getFertilizerById(id);
    FertilizerDto fertilizerDto = FertilizerDto.fromEntity(fertilizer);
    return ResponseEntity.ok(fertilizerDto);
  }

  /**
   * Creates a new fertilizer.
   *
   * @param fertilizerCreationDto the data transfer object details of the fertilizer to create.
   * @return ResponseEntity containing the created FertilizerDto object.
   */
  @PostMapping
  public ResponseEntity<FertilizerDto> createFertilizer(
      @RequestBody @Validated FertilizerCreationDto fertilizerCreationDto) {
    FertilizerDto createdFertilizer = fertilizerService.createFertilizer(fertilizerCreationDto);
    return ResponseEntity.status(HttpStatus.CREATED).body(createdFertilizer);
  }
}
