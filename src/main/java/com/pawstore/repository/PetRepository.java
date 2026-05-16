package com.pawstore.repository;

import com.pawstore.entity.Pet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface PetRepository extends JpaRepository<Pet, Long> {
    List<Pet> findByCategoryId(Long categoryId);

    List<Pet> findByStatus(String status);
}
