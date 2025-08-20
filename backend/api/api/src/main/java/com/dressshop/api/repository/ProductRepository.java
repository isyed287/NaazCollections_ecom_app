// src/main/java/com/dressshop/api/repository/ProductRepository.java
package com.dressshop.api.repository;


import com.dressshop.api.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;


public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findByCategoryIgnoreCase(String category);
    List<Product> findByNameContainingIgnoreCase(String q);
}