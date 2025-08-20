package com.dressshop.api.config;

import com.dressshop.api.model.Product;
import com.dressshop.api.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner initDatabase(ProductRepository repo) {
        return args -> {
            if (repo.count() == 0) {  // 👈 prevents duplicate inserts
                repo.save(new Product("Floral Summer Dress", 1499.00, "Light cotton floral dress",
                        "https://picsum.photos/seed/dress1/600/800", "Dress", 25));

                repo.save(new Product("Elegant Evening Gown", 5499.00, "Floor length gown",
                        "https://picsum.photos/seed/dress2/600/800", "Gown", 10));

                repo.save(new Product("Casual T-Shirt", 499.00, "Comfortable cotton t-shirt",
                        "https://picsum.photos/seed/tshirt1/600/800", "T-Shirt", 50));

                repo.save(new Product("Denim Jacket", 1999.00, "Classic blue denim jacket",
                        "https://picsum.photos/seed/jacket1/600/800", "Jacket", 15));
            }
        };
    }
}
