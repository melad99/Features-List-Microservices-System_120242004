package com.iug.feature.controller;

import com.iug.feature.client.CategoryClient;
import com.iug.feature.dto.CreateFeatureRequest;
import com.iug.feature.dto.FeatureDetailsResponse;
import com.iug.feature.entity.Feature;
import com.iug.feature.repo.FeatureRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/features")
public class FeatureController {

  private final FeatureRepository repo;
  private final CategoryClient categoryClient;

  public FeatureController(FeatureRepository repo, CategoryClient categoryClient) {
    this.repo = repo;
    this.categoryClient = categoryClient;
  }

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public Feature create(@RequestBody CreateFeatureRequest req) {
    return repo.save(new Feature(req.getName(), req.getDescription(), req.getStatus(), req.getCategoryId()));
  }

  @GetMapping
  public List<Feature> list() {
    return repo.findAll();
  }

  @GetMapping("/{id}")
  public Feature getById(@PathVariable Long id) {
    return repo.findById(id).orElseThrow(() -> new RuntimeException("Feature not found"));
  }

  // (d) Retrieve data from another microservice (category-service)
  @GetMapping("/{id}/details")
  public FeatureDetailsResponse details(@PathVariable Long id) {
    Feature f = repo.findById(id).orElseThrow(() -> new RuntimeException("Feature not found"));
    CategoryClient.CategoryResponse cat = categoryClient.getById(f.getCategoryId());

    FeatureDetailsResponse res = new FeatureDetailsResponse();
    res.id = f.getId();
    res.name = f.getName();
    res.description = f.getDescription();
    res.status = f.getStatus();
    res.categoryId = f.getCategoryId();
    res.categoryName = (cat != null) ? cat.name : null;
    return res;
  }
}
