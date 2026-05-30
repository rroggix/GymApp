package com.example.demo.model;

import com.example.demo.model.enums.TrainerSpecialization;
import jakarta.persistence.*;

@Entity
@Table(name = "trainer")
public class Trainer {

    private int id;
    private String name;
    private TrainerSpecialization trainerSpecialization;

    public Trainer(int id, String name, TrainerSpecialization trainerSpecialization) {
        this.id = id;
        this.name = name;
        this.trainerSpecialization = trainerSpecialization;
    }

    public Trainer(String name, TrainerSpecialization trainerSpecialization) {
        this.name = name;
        this.trainerSpecialization = trainerSpecialization;
    }

    public Trainer() {
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    @Column(name = "name", nullable = false)
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Enumerated(EnumType.STRING)
    @Column(name = "trainerSpecialization", unique = true)
    public TrainerSpecialization getTrainerSpecialization() {
        return trainerSpecialization;
    }

    public void setTrainerSpecialization(TrainerSpecialization trainerSpecialization) {
        this.trainerSpecialization = trainerSpecialization;
    }
}
