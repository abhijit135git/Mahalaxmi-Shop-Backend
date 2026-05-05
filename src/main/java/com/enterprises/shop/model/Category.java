package com.enterprises.shop.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Category {

    @Id
    private String name;

    public Category() {
    }

    public Category(String category) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setCName(String name) {
        this.name = name;
    }
}
