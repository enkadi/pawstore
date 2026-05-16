package com.pawstore.service;

import com.pawstore.dto.PetResponse;
import com.pawstore.entity.Category;
import com.pawstore.entity.Pet;
import com.pawstore.exception.ResourceNotFoundException;
import com.pawstore.repository.CategoryRepository;
import com.pawstore.repository.PetRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
public class PetService {

    private final PetRepository petRepository;
    private final CategoryRepository categoryRepository;

    public PetService(PetRepository petRepository, CategoryRepository categoryRepository) {
        this.petRepository = petRepository;
        this.categoryRepository = categoryRepository;
    }

    public List<PetResponse> getAllPets(){
        return petRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public PetResponse getPetById(Long id){
        Pet pet = petRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Pet", id));
        return toResponse(pet);
         }

    public List<PetResponse> getPetsByCategory(Long categoryId){
        return petRepository.findByCategoryId(categoryId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    private PetResponse toResponse(Pet pet){
        int ageMonths = (int) ChronoUnit.MONTHS.between(pet.getBirthDate(), LocalDate.now());

        String categoryName = categoryRepository.findById(pet.getCategoryId())
                .map(Category::getName)
                .orElse("Unknown");

        return new PetResponse(
                categoryName, pet.getName(), pet.getDescription(), pet.getBreed(), ageMonths,
                pet.getStatus(), pet.getPrice()
                );


    }


}
