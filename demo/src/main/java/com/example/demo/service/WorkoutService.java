package com.example.demo.service;

import com.example.demo.model.enums.WorkoutType;
import com.example.demo.model.dto.WorkoutDto;

import java.util.List;

public interface WorkoutService {

    WorkoutDto find(int id);

    int create(String name, WorkoutType workoutType, Double duration);

    List<WorkoutDto> findAll();

    void edit(int id, String name, WorkoutType workoutType, double duration);
}
