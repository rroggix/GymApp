package com.example.demo.service;

import com.example.demo.model.enums.TrainerSpecialization;
import com.example.demo.model.dto.TrainerDto;

import java.util.List;

public interface TrainerService {

    TrainerDto find(int id);

    int create(String name, TrainerSpecialization trainerSpecialization);

    List<TrainerDto> findAll();

    void edit(int id, String name, TrainerSpecialization trainerSpecialization);

    void deleteById(int id);
}

