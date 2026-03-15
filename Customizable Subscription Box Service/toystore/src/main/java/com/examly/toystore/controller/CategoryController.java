package com.examly.toystore.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.toystore.model.Category;
import com.examly.toystore.service.CategoryService;

@RestController
@RequestMapping("/categories")


public class CategoryController {
    private final CategoryService categoryService;

    public  CategoryController(CategoryService categoryService ) {
        this.categoryService=categoryService;
    }

    @GetMapping
    public ResponseEntity<List<Category>> getAllCategeries() {
        List<Category> categories=categoryService.getAllCategeries();
        if(categories.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(categories);
    }

    @GetMapping("/checkEmpty")
    public ResponseEntity<String> checkIfCategoryListIsEmpty() {
        if(categoryService.isCategoryListEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok("Category is Empty ");
    }

    @GetMapping("/{id}")
    public ResponseEntity<Category> getCategoryById(@PathVariable Long id) {
        Optional<Category> category =categoryService.getCategoryById(id);
        return category.map(ResponseEntity::ok)
        .orElseGet(() -> ResponseEntity.notFound().build());


    }

    @PostMapping
    public ResponseEntity<Category> createCategory(@RequestBody Category category) {
        try {
            return ResponseEntity.status(201).body(categoryService.createCategory(category));
        } catch(RuntimeException e) {
            return ResponseEntity.badRequest().body(null);
        }

    }

    @PutMapping("/{id}")
    public  ResponseEntity<Category> updateCategory(@PathVariable Long id, @RequestBody Category category) {
        Category updatedCategory=categoryService.updateCategory(id, category);
        return updatedCategory!= null ? ResponseEntity.ok(updatedCategory) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCategory(@PathVariable Long id) {
        return categoryService.deleteCategory(id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }

}

