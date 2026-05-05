package com.enterprises.shop.controller;

import com.enterprises.shop.model.Category;
import com.enterprises.shop.repository.CategoryRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = {"http://localhost:4200", "http://127.0.0.1:4200"})
@RestController
@RequestMapping("/api/categories")
public class CategoryController {

    @Autowired
    private CategoryRepo categoryRepo;

    @GetMapping
    public List<Category> getAllCategories() {
        return categoryRepo.findAll();
    }

    @PostMapping
    public ResponseEntity<String> addCategory(@RequestBody Category category) {
        if (categoryRepo.existsById(category.getName())) {
            return ResponseEntity.badRequest().body("Category already exists");
        }
        categoryRepo.save(category);
        return ResponseEntity.ok("Category added successfully");
    }
    @DeleteMapping("/delete/{name}")
    public ResponseEntity<String> deleteCategory(@PathVariable String name) {
        if (!categoryRepo.existsById(name)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Category not found");
        }
        categoryRepo.deleteById(name);
        return ResponseEntity.ok("Category deleted successfully");
    }
}
