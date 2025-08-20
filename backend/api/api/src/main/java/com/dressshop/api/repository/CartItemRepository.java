package com.dressshop.api.repository;

import com.dressshop.api.model.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CartItemRepository extends JpaRepository<CartItem, Long> {
    List<CartItem> findByCartId(String cartId);
    void deleteByCartId(String cartId);
    void deleteByCartIdAndProductId(String cartId, Long productId);
}
