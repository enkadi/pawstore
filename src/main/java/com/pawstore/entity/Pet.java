package com.pawstore.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@AllArgsConstructor
@Entity @Table(name = "pets")
@Setter @Getter
@NoArgsConstructor
public class Pet {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name, description;
    private Long categoryId;
    private LocalDate birthDate;

    private String breed;

    @Column(nullable = false)
    private BigDecimal price;

    @Column(nullable = false)
    private String status;
    private LocalDateTime createdAt;

    public enum PetType{
        DOG,
        CAT,
        BIRD,
        REPTILE,
        FISH
    }


}

