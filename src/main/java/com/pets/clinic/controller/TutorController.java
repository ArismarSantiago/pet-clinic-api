package com.pets.clinic.controller;

import com.pets.clinic.entities.Tutor;
import com.pets.clinic.service.TutorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/tutors")
public class TutorController {

    @Autowired
    private TutorService service;

    @GetMapping
    public ResponseEntity <List<Tutor>> findAll(){
        List<Tutor> list = service.findAll();
        return ResponseEntity.ok().body(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Tutor> findById(@PathVariable Long id) {
        Tutor tutor = service.findById(id);
        return ResponseEntity.ok().body(tutor);
    }

    @GetMapping("/name") public ResponseEntity<List<Tutor>> findByName(@PathVariable String name){
        List<Tutor> list = service.findByName(name);
        return ResponseEntity.ok().body(list);
    }

    @GetMapping("/email")
    public ResponseEntity<Tutor> findByEmail(@PathVariable String email){
        Tutor tutor = service.findByEmail(email);
        return ResponseEntity.ok().body(tutor);
    }

    @PostMapping
    public ResponseEntity <Tutor> insert(@RequestBody Tutor tutor){
            tutor = service.insert(tutor);

            URI uri = ServletUriComponentsBuilder
                    .fromCurrentRequest()
                    .path("/{id}")
                    .buildAndExpand(tutor.getId())
                    .toUri();

            return ResponseEntity.created(uri)
                    .body(tutor);
        }

        @PutMapping("/{id}")
    public ResponseEntity <Tutor> update(
            @PathVariable Long id, @RequestBody Tutor tutor){
        tutor = service.update(id, tutor);

        return ResponseEntity.ok().body(tutor);
        }

        @DeleteMapping("/{id}")
    public ResponseEntity <Void> delete(@PathVariable Long id){
            service.delete(id);
            return ResponseEntity.noContent().build();

        }



}
