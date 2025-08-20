// src/main/java/com/dressshop/api/repository/OrderRepository.java
package com.dressshop.api.repository;
import com.dressshop.api.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByCustomerEmail(String customerEmail);
}
