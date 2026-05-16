package com.pawstore.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;



@Getter
@AllArgsConstructor
@NoArgsConstructor
public class PetResponse {

    private String categoryName;
    private String name, description;
    private String breed;
    private int ageMonths;
    private String status;
    private BigDecimal price;


}
