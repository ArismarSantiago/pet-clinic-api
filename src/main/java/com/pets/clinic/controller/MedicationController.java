package com.pets.clinic.controller;

import com.pets.clinic.entities.Medication;
import com.pets.clinic.service.MedicationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/controller")
public class MedicationController {
    @Autowired
    private MedicationService service;

    @GetMapping
    public ResponseEntity <List<Medication>> findAll(){
        List<Medication> list = service.findAll();
        return ResponseEntity.ok().body(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity <Medication> findById(@PathVariable Long id){
        Medication medication = service.findById(id);
        return ResponseEntity.ok().body(medication);
    }

    @GetMapping("/name")
    public ResponseEntity <List<Medication>> findByName(String name){
        List<Medication> list = service.findByName(name);
        return ResponseEntity.ok().body(list);
    }

    @GetMapping("/manufacturer")
    public ResponseEntity<List<Medication>> findByManufacturer(String manufacturer){
        List<Medication> list = service.findByManufacturer(manufacturer);
        return ResponseEntity.ok().body(list);
    }

    @PostMapping
    public ResponseEntity <Medication> insert(@RequestBody Medication medication){
        medication = service.insert(medication);

        URI uri = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(medication.getId())
                .toUri();
        return  ResponseEntity.ok().body(medication);
    }

    @PutMapping("/{id}")
    public ResponseEntity <Medication> update(@PathVariable Long id, @RequestBody Medication medication){
        medication = service.update(id, medication);

        return ResponseEntity.ok().body(medication);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity <Void> delete(@RequestBody Medication medication){
        service.delete(medication);
        return ResponseEntity.noContent().build();
    }
}
