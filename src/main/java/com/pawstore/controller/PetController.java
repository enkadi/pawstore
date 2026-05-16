package com.pawstore.controller;


import com.pawstore.dto.PetResponse;
import com.pawstore.service.PetService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/pets")
public class PetController {

    private final PetService petService;

    public PetController(PetService petService) {
        this.petService = petService;
    }

    @GetMapping
    public ResponseEntity<List<PetResponse>> getAllPets(){
        return ResponseEntity.ok(petService.getAllPets());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PetResponse> getPetById(@PathVariable Long id){
        return ResponseEntity.ok(petService.getPetById(id));
    }

    @GetMapping("/category/{categoryId}")
    public ResponseEntity<List<PetResponse>> getPetsByByCategoryId(@PathVariable Long categoryId){
        return ResponseEntity.ok(petService.getPetsByCategory(categoryId));
    }
}
