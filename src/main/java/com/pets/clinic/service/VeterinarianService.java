package com.pets.clinic.service;

import com.pets.clinic.entities.Veterinarian;
import com.pets.clinic.exceptions.BusinessException;
import com.pets.clinic.repositories.VeterinarianRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VeterinarianService {
    @Autowired
    private VeterinarianRepository repository;


    public List<Veterinarian> findAll(){
        return repository.findAll();
    }

    public Veterinarian findById(Long id){
        return repository.findById(id)
                .orElseThrow(()-> new BusinessException("Veterinario não encontrado. Id: " + id));
    }

    public List<Veterinarian> findByEspeciality(String speciality){
        return repository.findBySpecialty(speciality);
    }

    public List<Veterinarian> findByName(String name){
        return repository.findByNameContaining(name);
    }

    public Veterinarian insert(Veterinarian veterinarian){
        if(repository.existsByNameAndSpecialty(veterinarian.getName(), veterinarian.getSpecialty())){
            throw new BusinessException("Veterinario ja cadastrado com essa especialidade," +
                    " atribua outro veterinario, ou outra especialidade!");
        }
        return repository.save(veterinarian);
    }

    public void delete(Long id){
        Veterinarian veterinarian = findById(id);
        if (!veterinarian.getAppointments().isEmpty()){
            throw new BusinessException("Não é possivel Excluir o veterinario se ele tiver consulta marcada, troque o veterinario responsavel ou desmarque a consulta!");
        }
        repository.deleteById(id);
    }

    public Veterinarian update(Long id, Veterinarian veterinarian){
        Veterinarian entity = findById(id);

        entity.setName(veterinarian.getName());
        entity.setSpecialty(veterinarian.getSpecialty());

        return repository.save(entity);
    }

}
