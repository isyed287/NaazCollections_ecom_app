package com.dressshop.api.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

@Entity
public class OrderItem {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long productId;
    private String productName;
    private Double unitPrice;
    private Integer quantity;

    @ManyToOne @JoinColumn(name = "order_id")
    @JsonBackReference
    private Order order;

    // getters/setters
    // ...
    public Long getId() { return id; }
    public Long getProductId() { return productId; }
    public void setProductId(Long v) { productId = v; }
    public String getProductName() { return productName; }
    public void setProductName(String v) { productName = v; }
    public Double getUnitPrice() { return unitPrice; }
    public void setUnitPrice(Double v) { unitPrice = v; }
    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer v) { quantity = v; }
    public Order getOrder() { return order; }
    public void setOrder(Order v) { order = v; }
}
