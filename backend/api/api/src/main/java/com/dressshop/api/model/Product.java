// src/main/java/com/dressshop/api/model/Product.java
package com.dressshop.api.model;


import jakarta.persistence.*;
import jakarta.validation.constraints.*;


@Entity
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @NotBlank
    private String name;


    @NotNull
    @DecimalMin("0.0")
    private Double price;


    @Size(max = 500)
    private String description;


    private String imageUrl;


    private String category; // e.g., "Saree", "Kurti", "Gown"


    @NotNull
    @Min(0)
    private Integer stock; // inventory count


    // ---- getters & setters ----
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public Integer getStock() { return stock; }
    public void setStock(Integer stock) { this.stock = stock; }

    // ✅ Default constructor (needed by JPA)
    public Product() {
    }

    // ✅ Custom constructor for seeding
    public Product(String name, double price, String description, String imageUrl, String category, int stock) {
        this.name = name;
        this.price = price;
        this.description = description;
        this.imageUrl = imageUrl;
        this.category = category;
        this.stock = stock;
    }



}