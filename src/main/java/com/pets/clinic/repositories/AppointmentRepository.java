package com.pets.clinic.repositories;

import com.pets.clinic.entities.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.List;

@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
    List<Appointment> findByPetId(Long petId);

    List<Appointment> findByVeterinarianId(Long veterinarianId);
    List<Appointment> findByDateBetween(
            Instant start,
            Instant end
    );
}
