package com.pets.clinic.repositories;

import com.pets.clinic.entities.Tutor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TutorRepository extends JpaRepository<Tutor, Long> {

    Optional<Tutor> findByEmail(String email);

    boolean existsByEmail(String email);

    List<Tutor> findByNameContaining(String name);

    List<Tutor> email(String email);
}
