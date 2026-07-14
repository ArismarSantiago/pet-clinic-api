package com.pets.clinic.repositories;

import com.pets.clinic.entities.Veterinarian;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VeterinarianRepository extends JpaRepository<Veterinarian, Long> {
    List<Veterinarian> findBySpecialty(String specialty);
    List<Veterinarian> findByNameContaining(String name);

    boolean existsByNameAndSpecialty(String name, String specialty);
}
