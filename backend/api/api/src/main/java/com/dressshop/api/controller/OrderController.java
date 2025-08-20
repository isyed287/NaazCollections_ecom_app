// src/main/java/com/dressshop/api/controller/OrderController.java
package com.dressshop.api.controller;

import com.dressshop.api.model.Order;
import com.dressshop.api.model.OrderItem;
import com.dressshop.api.repository.OrderRepository;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin(origins = "http://localhost:5173")
public class OrderController {
    private final OrderRepository repo;
    public OrderController(OrderRepository repo) { this.repo = repo; }

    // Customer creates order at checkout
    @PostMapping
    public Order create(@RequestBody Order incoming) {
        Order order = new Order();
        order.setCustomerName(incoming.getCustomerName());
        order.setCustomerEmail(incoming.getCustomerEmail());
        order.setCustomerPhone(incoming.getCustomerPhone());
        order.setShippingAddress(incoming.getShippingAddress());
        order.setTotalAmount(incoming.getTotalAmount());
        for (OrderItem i : incoming.getItems()) order.addItem(i);
        return repo.save(order);
    }

    // Admin views all orders
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping
    public List<Order> all() { return repo.findAll(); }

    @GetMapping("/by-email")
    public List<Order> getOrders(@RequestParam String customerEmail) {
        return repo.findByCustomerEmail(customerEmail);
    }


}
