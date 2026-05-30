package com.example.demo.model.dto;

import com.example.demo.model.enums.TrainerSpecialization;
import org.antlr.v4.runtime.misc.NotNull;

public class TrainerDto {

    private int id;
    private String name;
    private TrainerSpecialization trainerSpecialization;

    public TrainerDto(int id, String name, TrainerSpecialization trainerSpecialization) {
        this.id = id;
        this.name = name;
        this.trainerSpecialization = trainerSpecialization;
    }

    @NotNull
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    @NotNull
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @NotNull
    public TrainerSpecialization getTrainerSpecialization() {
        return trainerSpecialization;
    }

    public void setTrainerSpecialization(TrainerSpecialization trainerSpecialization) {
        this.trainerSpecialization = trainerSpecialization;
    }
}
