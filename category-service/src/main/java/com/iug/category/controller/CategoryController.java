package com.iug.category.controller;

import com.iug.category.dto.CreateCategoryRequest;
import com.iug.category.entity.Category;
import com.iug.category.repo.CategoryRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/categories")
public class CategoryController {

  private final CategoryRepository repo;

  public CategoryController(CategoryRepository repo) {
    this.repo = repo;
  }

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public Category create(@RequestBody CreateCategoryRequest req) {
    return repo.save(new Category(req.getName()));
  }

  @GetMapping("/{id}")
  public Category getById(@PathVariable Long id) {
    return repo.findById(id).orElseThrow(() -> new RuntimeException("Category not found"));
  }

  @GetMapping
  public List<Category> list() {
    return repo.findAll();
  }
}
