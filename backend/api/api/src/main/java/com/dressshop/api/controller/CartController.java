package com.dressshop.api.controller;

import com.dressshop.api.model.*;
import com.dressshop.api.repository.CartItemRepository;
import com.dressshop.api.repository.OrderRepository;
import com.dressshop.api.repository.ProductRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/cart")
@CrossOrigin(origins = "http://localhost:5173", allowCredentials = "true")
public class CartController {

    private final CartItemRepository cartRepo;
    private final ProductRepository productRepo;
    private final OrderRepository orderRepo;

    public CartController(CartItemRepository cartRepo, ProductRepository productRepo, OrderRepository orderRepo){
        this.cartRepo = cartRepo;
        this.productRepo = productRepo;
        this.orderRepo = orderRepo;
    }

    // Generate new cart ID
    @GetMapping("/new")
    public String newCartId() {
        return UUID.randomUUID().toString();
    }

    // Add item to cart
    @PostMapping("/add")
    public ResponseEntity<?> addToCart(@RequestParam String cartId, @RequestBody CartItem incoming) {
        if (cartId == null || cartId.isBlank())
            return ResponseEntity.badRequest().body("{\"error\":\"cartId required\"}");

        List<CartItem> existing = cartRepo.findByCartId(cartId).stream()
                .filter(ci -> ci.getProductId().equals(incoming.getProductId()))
                .collect(Collectors.toList());

        if (!existing.isEmpty()) {
            CartItem ci = existing.get(0);
            ci.setQuantity(ci.getQuantity() + (incoming.getQuantity() == null ? 1 : incoming.getQuantity()));
            cartRepo.save(ci);
            return ResponseEntity.ok(ci);
        }

        if (incoming.getQuantity() == null) incoming.setQuantity(1);
        incoming.setCartId(cartId);
        CartItem saved = cartRepo.save(incoming);
        return ResponseEntity.ok(saved);
    }

    // Get cart items
    @GetMapping
    public List<CartItem> getCart(@RequestParam String cartId) {
        return cartRepo.findByCartId(cartId);
    }

    // Remove item from cart
    @DeleteMapping("/{cartId}/remove/{productId}")
    @Transactional
    public ResponseEntity<?> remove(@PathVariable String cartId, @PathVariable Long productId) {
        cartRepo.deleteByCartIdAndProductId(cartId, productId);
        return ResponseEntity.noContent().build();
    }

    // Checkout cart
    @PostMapping("/checkout")
    @Transactional
    public ResponseEntity<?> checkout(@RequestParam String cartId, @RequestBody Order customerInfo) {
        try {
            List<CartItem> items = cartRepo.findByCartId(cartId);
            if (items.isEmpty())
                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                        .body("{\"error\":\"Cart is empty\"}");

            // Verify stock and product existence
            for (CartItem ci : items) {
                Product prod = productRepo.findById(ci.getProductId()).orElse(null);
                if (prod == null)
                    return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                            .body("{\"error\":\"Product not found: " + ci.getProductId() + "\"}");

                if (prod.getStock() < ci.getQuantity())
                    return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                            .body("{\"error\":\"Insufficient stock for product: " + prod.getName() + "\"}");
            }

            // Create order
            Order order = new Order();
            order.setCustomerName(customerInfo.getCustomerName());
            order.setCustomerEmail(customerInfo.getCustomerEmail());
            order.setCustomerPhone(customerInfo.getCustomerPhone());
            order.setShippingAddress(customerInfo.getShippingAddress());

            double total = 0;
            for (CartItem ci : items) {
                OrderItem oi = new OrderItem();
                oi.setProductId(ci.getProductId());
                oi.setProductName(ci.getProductName());
                oi.setUnitPrice(ci.getUnitPrice());
                oi.setQuantity(ci.getQuantity());
                order.addItem(oi);

                total += ci.getUnitPrice() * ci.getQuantity();

                // Decrement stock
                Product prod = productRepo.findById(ci.getProductId()).get();
                prod.setStock(prod.getStock() - ci.getQuantity());
                productRepo.save(prod);
            }

            order.setTotalAmount(total);
            Order saved = orderRepo.save(order);

            // Clear cart
            cartRepo.deleteByCartId(cartId);

            return ResponseEntity.status(HttpStatus.CREATED).body(saved);

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("{\"error\":\"" + e.getMessage() + "\"}");
        }
    }
}
