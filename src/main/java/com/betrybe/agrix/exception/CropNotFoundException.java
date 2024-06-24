package com.betrybe.agrix.exception;

/**
 * Crop Not Found Exception.
 */
public class CropNotFoundException extends NotFoundException {
  public CropNotFoundException() {
    super("Plantação não encontrada!");
  }
}