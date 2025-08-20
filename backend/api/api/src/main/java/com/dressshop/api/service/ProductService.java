//// src/main/java/com/dressshop/api/service/ProductService.java
//package com.dressshop.api.service;
//
//
//import com.dressshop.api.model.Product;
//import com.dressshop.api.repository.ProductRepository;
//import org.springframework.stereotype.Service;
//
//
//import java.util.List;
//import java.util.Optional;
//
//
//@Service
//public class ProductService {
//    private final ProductRepository repo;
//    public ProductService(ProductRepository repo) { this.repo = repo; }
//
//
//    public List<Product> all() { return repo.findAll(); }
//    public Optional<Product> byId(Long id) { return repo.findById(id); }
//    public List<Product> byCategory(String c) { return repo.findByCategoryIgnoreCase(c); }
//    public List<Product> search(String q) { return repo.findByNameContainingIgnoreCase(q); }
//    public Product create(Product p) { return repo.save(p); }
//    public Product update(Long id, Product p) {
//        p.setId(id);
//        return repo.save(p);
//    }
//    public void delete(Long id) { repo.deleteById(id); }
//}