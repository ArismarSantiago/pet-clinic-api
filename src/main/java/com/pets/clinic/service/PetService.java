package com.pets.clinic.service;

import com.pets.clinic.entities.Pet;
import com.pets.clinic.exceptions.BusinessException;
import com.pets.clinic.repositories.PetRepository;
import org.hibernate.sql.Insert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PetService {

    @Autowired
    private PetRepository repository;

    public List<Pet> findAll(){
       return repository.findAll();
    }

    public List<Pet> findByName(String name){
        return repository.findByNameContaining(name);
    }

    public List<Pet> findByTutorId(Long tutorId){
        return repository.findByTutorId(tutorId);
    }

    public List<Pet> findBySpecie(String species){
        return repository.findBySpecies(species);
    }

    public List<Pet> findByBreed(String breed){
        return repository.findByBreed(breed);
    }

    public Pet findById(Long id){
        return repository.findById(id)
                .orElseThrow(() -> new BusinessException("Pet não encontrado. Id: " + id));
    }

    public Pet insert(Pet pet){
        return repository.save(pet);
    }


    public void delete(Long id) {
        Pet pet = findById(id);
        if (!pet.getAppointments().isEmpty()) {
            throw new BusinessException("Desmarque a consulta antes de remover o pet!");
        }
        repository.deleteById(id);
    }

    public Pet update(Long id, Pet pet){
        Pet entity = findById(id);

        entity.setName(pet.getName());
        entity.setBreed(pet.getBreed());
        entity.setSpecies(pet.getSpecies());
        entity.setWeight(pet.getWeight());
        entity.setBirthDate(pet.getBirthDate());

        return repository.save(entity);

    }

}
