package com.example.shoppingcart.model;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;

@Entity
@Table(name = "product")
@Data
public class Product {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Column(nullable = false)
    private BigDecimal price;

    @Column(columnDefinition = "text")
    private String description;

    @Column(name = "in_stock", nullable = false)
    private Boolean inStock = true;
}
