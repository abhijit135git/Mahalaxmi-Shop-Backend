package com.enterprises.shop.model;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
@Entity
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;   // Auto-generated primary key

    @Column(unique = true, nullable = false)
    private String name;   // Unique product name

    private String category;
    private String description;
    private Integer stock;
    private BigDecimal price;
    private String size;
}
