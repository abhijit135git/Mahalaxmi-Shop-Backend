package com.enterprises.shop.repository;

import com.enterprises.shop.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ProductRepo extends JpaRepository<Product, Long> {

    @Query("SELECT DISTINCT p.category FROM Product p ORDER BY p.category ASC")
    List<String> findDistinctCategoriesSorted();

    boolean existsByName(String name);

    Product findByName(String name);

    void deleteByName(String name);
}
