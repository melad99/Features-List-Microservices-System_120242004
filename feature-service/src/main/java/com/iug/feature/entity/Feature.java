package com.iug.feature.entity;

import javax.persistence.*;

@Entity
@Table(name = "features")
public class Feature {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false)
  private String name;

  private String description;

  @Column(nullable = false)
  private String status;

  @Column(nullable = false)
  private Long categoryId;

  public Feature() {}

  public Feature(String name, String description, String status, Long categoryId) {
    this.name = name;
    this.description = description;
    this.status = status;
    this.categoryId = categoryId;
  }

  public Long getId() { return id; }
  public String getName() { return name; }
  public String getDescription() { return description; }
  public String getStatus() { return status; }
  public Long getCategoryId() { return categoryId; }

  public void setName(String name) { this.name = name; }
  public void setDescription(String description) { this.description = description; }
  public void setStatus(String status) { this.status = status; }
  public void setCategoryId(Long categoryId) { this.categoryId = categoryId; }
}
