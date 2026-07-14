package com.pets.clinic.controller;

import com.pets.clinic.entities.Veterinarian;
import com.pets.clinic.service.VeterinarianService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/Veterinarians")
public class VeterinarianController {

    @Autowired
    private VeterinarianService service;

    @GetMapping
    public ResponseEntity <List<Veterinarian>> findAll(){
        List<Veterinarian> list = service.findAll();
        return ResponseEntity.ok().body(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity <Veterinarian> findById(Long id){
        Veterinarian veterinarian = service.findById(id);
        return ResponseEntity.ok().body(veterinarian);
    }

    @GetMapping("/speciality")
    public ResponseEntity <List<Veterinarian>> findBySpeciality(String speciality){
        List<Veterinarian> list = service.findByEspeciality(speciality);
        return ResponseEntity.ok().body(list);
    }

    @GetMapping("/name")
    public ResponseEntity <List<Veterinarian>> findByName(String name){
        List<Veterinarian> list = service.findByName(name);

        return ResponseEntity.ok().body(list);

    }

    @PostMapping
    public ResponseEntity <Veterinarian> insert(@RequestBody Veterinarian veterinarian){
        veterinarian = service.insert(veterinarian);

        URI uri = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(veterinarian.getName())
                .toUri();
        return ResponseEntity.ok().body(veterinarian);
    }

    @PutMapping("/{id}")
    public ResponseEntity <Veterinarian> update(@PathVariable Long id, @RequestBody Veterinarian veterinarian){
        veterinarian = service.update(id, veterinarian);

        return ResponseEntity.ok().body(veterinarian);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity <Void> delete(Long id){
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}