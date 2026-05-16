package com.pawstore.dto;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public class ProductResponse {

    private Long id;
    private String categoryName;   // name not id
    private String name;
    private String description;
    private BigDecimal price;
    private Integer stockQuantity;
}