package com.pets.clinic.controller;

import com.pets.clinic.entities.Appointment;
import com.pets.clinic.service.AppointmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.support.StandardServletMultipartResolver;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.time.Instant;
import java.util.List;

@RestController
@RequestMapping("/appointments")
public class AppointmentController {

    @Autowired
    private AppointmentService service;
    @Autowired
    private StandardServletMultipartResolver standardServletMultipartResolver;

    @GetMapping
    public ResponseEntity<List<Appointment>> findAll(){
        List<Appointment> list = service.findAll();
        return ResponseEntity.ok().body(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity <Appointment> findById(@PathVariable Long id){
        Appointment appointment = service.findById(id);
        return ResponseEntity.ok().body(appointment);
    }

    @GetMapping("/name")
    public ResponseEntity <List<Appointment>> findByPetId(@PathVariable Long id){
        List<Appointment> list = service.findByPetId(id);
        return ResponseEntity.ok().body(list);
    }

    @GetMapping("/date")
    public ResponseEntity <List<Appointment>> findByDateBetween(
            @PathVariable Instant start, @PathVariable Instant end){
        List<Appointment> list = service.findByDateBetween(start, end);

        return ResponseEntity.ok().body(list);
    }

    @GetMapping("/veterinarianId")
        public ResponseEntity <List<Appointment>> findByVeterinarianId(@PathVariable Long id){
            List<Appointment> list = service.findByVeterinarianId(id);
            return ResponseEntity.ok().body(list);
        }
    @PostMapping
    public ResponseEntity <Appointment> insert(@RequestBody Appointment appointment){
        appointment = service.insert(appointment);

        URI uri = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(appointment.getId())
                .toUri();
        return ResponseEntity.ok().body(appointment);
    }

    @PutMapping("/{id}")
    public ResponseEntity <Appointment> update(
            @PathVariable Long id, @RequestBody Appointment appointment){
        appointment = service.update(id, appointment);
        return ResponseEntity.ok().body(appointment);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity <Void> delete(@PathVariable Long id){
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
