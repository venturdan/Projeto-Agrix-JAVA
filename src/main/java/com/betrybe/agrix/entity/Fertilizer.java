package com.betrybe.agrix.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import java.util.HashSet;
import java.util.Set;

/**
 * Fertilizer Entity.
 */
@Entity
public class Fertilizer {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Integer id;

  private String name;
  private String brand;
  private String composition;

  @ManyToMany(mappedBy = "fertilizers")
  private Set<Crop> crops = new HashSet<>();

  /**
   * Default constructor.
   */
  public Fertilizer() {
    // Default constructor for JPA
  }

  /**
   * Constructs a new Fertilizer with the specified details.
   *
   * @param name        the name of the fertilizer.
   * @param brand       the brand of the fertilizer.
   * @param composition the composition of the fertilizer.
   */
  public Fertilizer(String name, String brand, String composition) {
    this.name = name;
    this.brand = brand;
    this.composition = composition;
  }

  // Getters and setters

  public Integer getId() {
    return id;
  }

  public void setId(Integer id) {
    this.id = id;
  }

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public String getBrand() {
    return brand;
  }

  public void setBrand(String brand) {
    this.brand = brand;
  }

  public String getComposition() {
    return composition;
  }

  public void setComposition(String composition) {
    this.composition = composition;
  }

  public Set<Crop> getCrops() {
    return crops;
  }

  public void setCrops(Set<Crop> crops) {
    this.crops = crops;
  }
}