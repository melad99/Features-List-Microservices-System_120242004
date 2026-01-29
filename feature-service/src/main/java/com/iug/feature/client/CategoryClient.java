package com.iug.feature.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "category-service")
public interface CategoryClient {

  @GetMapping("/categories/{id}")
  CategoryResponse getById(@PathVariable("id") Long id);

  class CategoryResponse {
    public Long id;
    public String name;
  }
}
