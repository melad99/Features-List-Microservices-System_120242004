package com.iug.feature.dto;

public class CreateFeatureRequest {
  private String name;
  private String description;
  private String status;
  private Long categoryId;

  public String getName() { return name; }
  public String getDescription() { return description; }
  public String getStatus() { return status; }
  public Long getCategoryId() { return categoryId; }

  public void setName(String name) { this.name = name; }
  public void setDescription(String description) { this.description = description; }
  public void setStatus(String status) { this.status = status; }
  public void setCategoryId(Long categoryId) { this.categoryId = categoryId; }
}
