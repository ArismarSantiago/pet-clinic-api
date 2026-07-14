package com.pets.clinic.testConfig;

import com.pets.clinic.entities.*;
import com.pets.clinic.repositories.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;


@Configuration
public class TestConfig implements CommandLineRunner {

    @Autowired
    private PetRepository petRepository;

    @Autowired
    private VeterinarianRepository veterinarianRepository;

    @Autowired
    private TutorRepository tutorRepository;

    @Autowired
    private MedicationRepository medicationRepository;

    @Autowired
    private AppointmentRepository appointmentRepository;


    public void run(String... args) throws Exception{

        Tutor t1 = new Tutor("João Silva", "joao.silva@email.com", "65999990001");
        Tutor t2 = new Tutor("Maria Oliveira", "maria.oliveira@email.com", "65999990002");
        Tutor t3 = new Tutor("Carlos Souza", "carlos.souza@email.com", "65999990003");
        Tutor t4 = new Tutor("Ana Pereira", "ana.pereira@email.com", "65999990004");
        Tutor t5 = new Tutor("Fernanda Lima", "fernanda.lima@email.com", "65999990005");

        Veterinarian v1 = new Veterinarian("Dr. Lucas Almeida", "Clínico Geral");
        Veterinarian v2 = new Veterinarian("Dra. Beatriz Costa", "Dermatologia");
        Veterinarian v3 = new Veterinarian("Dr. Rafael Gomes", "Cirurgia");

        Medication m1 = new Medication("Antipulgas Plus", "VetPharma");
        Medication m2 = new Medication("Antibiótico Pet", "AnimalMed");
        Medication m3 = new Medication("Vermífugo Total", "PetLife");
        Medication m4 = new Medication("Anti-inflamatório Vet", "BioAnimal");
        Medication m5 = new Medication("Shampoo Dermatológico", "VetCare");

        Pet p1 = new Pet(
                "Thor",
                "Cachorro",
                "Labrador",
                LocalDate.of(2020, 3, 15),
                32.5,
                t1
        );

        Pet p2 = new Pet(
                "Luna",
                "Gato",
                "Siamês",
                LocalDate.of(2022, 8, 10),
                4.2,
                t1
        );

        Pet p3 = new Pet(
                "Mel",
                "Cachorro",
                "Shih Tzu",
                LocalDate.of(2021, 1, 22),
                6.8,
                t2
        );

        Pet p4 = new Pet(
                "Max",
                "Cachorro",
                "Pastor Alemão",
                LocalDate.of(2019, 7, 2),
                38.0,
                t3
        );

        Pet p5 = new Pet(
                "Nina",
                "Gato",
                "Persa",
                LocalDate.of(2023, 2, 14),
                3.9,
                t4
        );

        Pet p6 = new Pet(
                "Bob",
                "Cachorro",
                "Poodle",
                LocalDate.of(2020, 12, 1),
                8.5,
                t5
        );

        Appointment a1 = new Appointment(
                Instant.parse("2026-07-09T10:00:00Z"),
                "Consulta de rotina",
                120.0,
                p1,
                v1
        );

        Appointment a2 = new Appointment(
                Instant.parse("2026-07-10T14:30:00Z"),
                "Problema de pele",
                180.0,
                p5,
                v2
        );

        Appointment a3 = new Appointment(
                Instant.parse("2026-07-11T09:00:00Z"),
                "Vacinação",
                90.0,
                p2,
                v1
        );

        Appointment a4 = new Appointment(
                Instant.parse("2026-07-12T16:00:00Z"),
                "Avaliação para cirurgia",
                250.0,
                p4,
                v3
        );

        Appointment a5 = new Appointment(
                Instant.parse("2026-07-13T11:00:00Z"),
                "Vermifugação",
                100.0,
                p6,
                v1
        );

        a1.getMedications().add(m3);

        a2.getMedications().add(m5);

        a3.getMedications().add(m2);

        a4.getMedications().add(m4);
        a4.getMedications().add(m2);

        a5.getMedications().add(m3);


        tutorRepository.saveAll(List.of(t1, t2, t3, t4, t5));

        veterinarianRepository.saveAll(List.of(v1, v2, v3));

        medicationRepository.saveAll(List.of(m1, m2, m3, m4, m5));

        petRepository.saveAll(List.of(
                p1, p2, p3,
                p4, p5, p6
        ));

        appointmentRepository.saveAll(List.of(
                a1, a2, a3,
                a4, a5
        ));



    }
}
