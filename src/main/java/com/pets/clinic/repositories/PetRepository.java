package com.pets.clinic.repositories;

import com.pets.clinic.entities.Pet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PetRepository extends JpaRepository<Pet, Long> {
    List<Pet> findBySpecies(String species);

    List<Pet> findByNameContaining(String name);

    List<Pet> findByTutorId(Long tutorId);

    List<Pet> findByBreed(String breed);


}
