package com.pets.clinic.service;

import com.pets.clinic.entities.Medication;
import com.pets.clinic.exceptions.BusinessException;
import com.pets.clinic.repositories.MedicationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MedicationService {
    @Autowired
    private MedicationRepository repository;

    public List<Medication> findAll(){
        return repository.findAll();
    }

    public Medication findById(Long id){
        return repository.findById(id)
                .orElseThrow(() -> new BusinessException("Não encontrado nenhum medicamento com esse Id: " + id));
    }

    public List<Medication> findByName(String name){
        return repository.findByNameContaining(name);
    }

    public List<Medication> findByManufacturer(String manufacturer){
        return repository.findByManufacturer(manufacturer);
    }

    public Medication insert(Medication medication){
       if(repository.existsByNameAndManufacturer(medication.getName(), medication.getManufacturer())){
           throw new BusinessException("Esse medicamento ja foi cadastrado!");

        }
        return repository.save(medication);
    }

    public void delete(Medication medication){

        repository.delete(medication);
    }

    public Medication update(Long id, Medication medication){
        Medication entity = findById(id);
        entity.setName(medication.getName());
        entity.setManufacturer(medication.getManufacturer());

        return repository.save(entity);
    }

}
