package com.enterprises.shop.controller;

import com.enterprises.shop.model.Product;
import com.enterprises.shop.repository.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins = {"http://localhost:4200", "http://127.0.0.1:4200"})
public class ProductController {

    private final ProductRepo repo;

    @Autowired
    public ProductController(ProductRepo repo) {
        this.repo = repo;
    }

    /** 🔹 Get all products */
    @GetMapping("/getAll")
    public List<Product> getAllProducts() {
        return repo.findAll();
    }

    /** 🔹 Get one product by ID */
    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable Long id) {
        return repo.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /** 🔹 Get distinct product categories */
    @GetMapping("/getCategories")
    public List<String> getCategories() {
        return repo.findDistinctCategoriesSorted();
    }

    /** 🔹 Add a new product */
    @PostMapping("/add")
    public ResponseEntity<?> addNewProduct(@RequestBody Product product) {

        if (repo.existsByName(product.getName())) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body("Product name must be unique!");
        }

        Product saved = repo.save(product);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    /** 🔹 Update product (PUT full update) */
    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateProduct(
            @PathVariable Long id,
            @RequestBody Product dto) {

        return repo.findById(id).map(existing -> {

            // Check if new name conflicts with another product
            if (!existing.getName().equals(dto.getName()) &&
                    repo.existsByName(dto.getName())) {

                return ResponseEntity.status(HttpStatus.CONFLICT)
                        .body("Product name already exists!");
            }

            existing.setName(dto.getName());
            existing.setCategory(dto.getCategory());
            existing.setDescription(dto.getDescription());
            existing.setPrice(dto.getPrice());
            existing.setStock(dto.getStock());
            existing.setSize(dto.getSize());

            Product updated = repo.save(existing);
            return ResponseEntity.ok(updated);

        }).orElse(ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("Product not found"));
    }

    /** 🔹 Partial update (PATCH) */
    @PatchMapping("/updatePartial/{id}")
    public ResponseEntity<?> updateExistingProduct(
            @PathVariable Long id,
            @RequestBody Product dto) {

        return repo.findById(id).map(product -> {

            if (dto.getName() != null &&
                    !dto.getName().equals(product.getName()) &&
                    repo.existsByName(dto.getName())) {

                return ResponseEntity.status(HttpStatus.CONFLICT)
                        .body("Product name already exists!");
            }

            if (dto.getName() != null) product.setName(dto.getName());
            if (dto.getCategory() != null) product.setCategory(dto.getCategory());
            if (dto.getDescription() != null) product.setDescription(dto.getDescription());
            if (dto.getPrice() != null) product.setPrice(dto.getPrice());
            if (dto.getStock() != null) product.setStock(dto.getStock());
            if (dto.getSize() != null) product.setSize(dto.getSize());

            Product updated = repo.save(product);
            return ResponseEntity.ok(updated);

        }).orElse(ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("Product not found"));
    }

    /** 🔹 Delete product by ID */
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable Long id) {

        if (!repo.existsById(id)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Product not found");
        }

        repo.deleteById(id);
        return ResponseEntity.ok("Product deleted successfully");
    }
}
