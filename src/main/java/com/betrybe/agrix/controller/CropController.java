package com.betrybe.agrix.controller;

import com.betrybe.agrix.dto.CropDto;
import com.betrybe.agrix.dto.FertilizerDto;
import com.betrybe.agrix.entity.Crop;
import com.betrybe.agrix.entity.Fertilizer;
import com.betrybe.agrix.exception.CropNotFoundException;
import com.betrybe.agrix.exception.FertilizerNotFoundException;
import com.betrybe.agrix.service.CropService;
import com.betrybe.agrix.service.FertilizerService;
import java.util.List;
import java.util.Set;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.annotation.Secured;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controller for handling crop-related HTTP requests.
 */
@RestController
@RequestMapping("/crops")
public class CropController {

  @Autowired
  private CropService cropService;

  @Autowired
  private FertilizerService fertilizerService;

  @Secured({"ROLE_MANAGER", "ROLE_ADMIN"})
  @GetMapping
  public List<CropDto> getAllCrops() {
    return cropService.findAll();
  }

  @GetMapping("/{id}")
  public CropDto getCropById(@PathVariable Integer id) throws CropNotFoundException {
    Crop crop = cropService.findById(id);
    return CropDto.fromEntity(crop);
  }

  @GetMapping("/search")
  public List<CropDto> searchCrops(@RequestParam String start, @RequestParam String end) {
    return cropService.findByDate(start, end);
  }

  /**
   * Retrieves a crop by its ID.
   *
   * @param cropId the ID of the crop
   * @return the CropDto object corresponding to the given ID
   * @throws CropNotFoundException if the crop with the specified ID is not found
   */
  @GetMapping("/{cropId}/fertilizers")
  public List<FertilizerDto> getCropFertilizers(@PathVariable Integer cropId)
      throws CropNotFoundException {
    Set<Fertilizer> fertilizers = cropService.getAllFertilizersByCropId(cropId);
    return fertilizers.stream()
        .map(FertilizerDto::fromEntity)
        .toList();
  }

  /**
   * Associates a fertilizer with a crop.
   *
   * @param cropId       the ID of the crop
   * @param fertilizerId the ID of fertilizer
   * @return a ResponseEntity indicating the result of the operation
   * @throws CropNotFoundException if the crop is not found
   * @throws FertilizerNotFoundException if the fertilizer is not found
   */
  @PostMapping("/{cropId}/fertilizers/{fertilizerId}")
  public ResponseEntity<String>
      addFertilizerToCrop(@PathVariable Integer cropId,
                      @PathVariable Integer fertilizerId)
      throws CropNotFoundException, FertilizerNotFoundException {
    cropService.addFertilizerToCrop(cropId, fertilizerId);
    return ResponseEntity.status(HttpStatus.CREATED)
        .body("Fertilizante e plantação associados com sucesso!");
  }
}
