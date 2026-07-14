package com.pets.clinic.controller;

import com.pets.clinic.entities.Pet;
import com.pets.clinic.service.PetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/pets")
public class PetController {

    @Autowired
    private PetService service;

    @GetMapping
    public ResponseEntity <List<Pet>> findAll(){
        List<Pet> list = service.findAll();
        return ResponseEntity.ok().body(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity <Pet> findById(@PathVariable Long id){
        Pet pet = service.findById(id);
        return ResponseEntity.ok().body(pet);
    }

    @GetMapping("/name")
    public ResponseEntity <List<Pet>> findByName(@PathVariable String name){
        List<Pet> list = service.findByName(name);
        return ResponseEntity.ok().body(list);
    }

    @GetMapping("/TutorId")
    public ResponseEntity <List<Pet>> findByTutorId(@PathVariable Long id){
        List<Pet> list = service.findByTutorId(id);
        return ResponseEntity.ok().body(list);
    }

    @GetMapping("/species")
    public ResponseEntity <List<Pet>> findBySpecies(@PathVariable String species){
        List<Pet> list = service.findBySpecie(species);
        return ResponseEntity.ok().body(list);
    }

    @GetMapping("/breed")
    public ResponseEntity <List<Pet>> findByBreed(@PathVariable String breed){
        List<Pet> list = service.findByBreed(breed);
        return ResponseEntity.ok().body(list);
    }

    @PostMapping
    public ResponseEntity<Pet> insert(@RequestBody Pet pet){
        pet = service.insert(pet);

        URI uri = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(pet.getId())
                .toUri();
        return ResponseEntity.ok().body(pet);

    }

    @PutMapping("/{id}")
    public ResponseEntity<Pet> update(@PathVariable Long id, @RequestBody Pet pet){
        pet = service.update(id, pet);
        return ResponseEntity.ok().body(pet);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity <Void> delete (@PathVariable Long id){
        service.delete(id);

        return ResponseEntity.noContent().build();
    }

}
