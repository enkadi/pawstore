package com.pawstore.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;


// Product.java
@Entity
@Table(name = "products")
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "category_id", nullable = false)
    private Long categoryId;

    @Column(name = "name", nullable = false)
    private String name;

    private String description;

    @Column(nullable = false)
    private BigDecimal price;

    @Column(name = "stock_quantity", nullable = false)
    private Integer stockQuantity;

    @Column(name = "created_at")
    private LocalDateTime createdAt;
}



//    id             BIGINT         PRIMARY KEY,
//    category_id    BIGINT         NOT NULL REFERENCES categories(id),
//    name           VARCHAR(255)   NOT NULL,
//    description    TEXT,
//    price          DECIMAL(10,2)  NOT NULL CHECK (price > 0),
//    stock_quantity INT            NOT NULL DEFAULT 0 CHECK (stock_quantity >= 0),
//    created_at     TIMESTAMP      DEFAULT NOW()


