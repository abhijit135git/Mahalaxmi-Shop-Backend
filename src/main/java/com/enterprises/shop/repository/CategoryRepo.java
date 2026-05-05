package com.enterprises.shop.repository;

import com.enterprises.shop.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepo extends JpaRepository<Category, String> {

    boolean existsByName(String name);
}
