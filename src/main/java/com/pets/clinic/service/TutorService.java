package com.pets.clinic.service;

import com.pets.clinic.entities.Tutor;
import com.pets.clinic.exceptions.BusinessException;
import com.pets.clinic.repositories.TutorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TutorService {
    @Autowired
    private TutorRepository repository;

    public List<Tutor> findAll() {
        return repository.findAll();
    }

    public Tutor findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new BusinessException(
                                "Tutor não encontrado. Id: " + id));
    }

    public Tutor findByEmail(String email) {
        return repository.findByEmail(email)
                .orElseThrow(() -> new BusinessException("Email não encontrado. Email: " + email));
    }

    public List<Tutor> findByName(String name) {
        return repository.findByNameContaining(name);
    }

    public Tutor insert(Tutor tutor) {
        if (repository.existsByEmail(tutor.getEmail())) {
            throw new BusinessException("Esse email ja se encontra em uso.");
        } else {
            return repository.save(tutor);
        }
    }

    public void delete(Long id) {
        Tutor tutor = findById(id);
        if (!tutor.getPets().isEmpty()) {
            throw new BusinessException("Não é possivel excluir sem antes remover todos os pets!!");
        }
        repository.deleteById(id);
    }

    public Tutor update(Long id, Tutor tutor){
        Tutor entity = findById(id);

        entity.setName(tutor.getName());
        entity.setEmail(tutor.getEmail());
        entity.setPhone(tutor.getPhone());

        return repository.save(entity);
    }
}


