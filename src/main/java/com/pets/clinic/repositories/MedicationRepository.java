package com.pets.clinic.repositories;

import com.pets.clinic.entities.Medication;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MedicationRepository extends JpaRepository<Medication, Long> {
    List<Medication> findByNameContaining(String name);
    List<Medication> findByManufacturer(String manufacturer);
    boolean existsByNameAndManufacturer (String name, String manufacturer);
}
