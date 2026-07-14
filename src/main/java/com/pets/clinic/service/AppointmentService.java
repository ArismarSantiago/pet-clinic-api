package com.pets.clinic.service;

import com.pets.clinic.entities.Appointment;
import com.pets.clinic.exceptions.BusinessException;
import com.pets.clinic.repositories.AppointmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
public class AppointmentService {
    @Autowired
    private AppointmentRepository repository;

    public List<Appointment> findAll(){
        return repository.findAll();
    }

    public Appointment findById(Long id){
        return repository.findById(id)
                .orElseThrow(() -> new BusinessException("Não existe consulta com esse Id: " + id));
    }

    public List<Appointment> findByDateBetween(Instant start, Instant end){
        return repository.findByDateBetween(start, end);
    }

    public List<Appointment> findByPetId(Long petId){
        return repository.findByPetId(petId);
    }

    public List<Appointment> findByVeterinarianId(Long veterinarianId){
        return repository.findByVeterinarianId(veterinarianId);
    }

    public Appointment insert(Appointment appointment){
        return repository.save(appointment);
    }

    public void delete(Long id){
        repository.deleteById(id);
    }

    public Appointment update(Long id, Appointment appointment){
        Appointment entity = findById(id);

        entity.setDate(appointment.getDate());
        entity.setDescription(appointment.getDescription());
        entity.setPrice(appointment.getPrice());

        return  repository.save(entity);
    }
}


