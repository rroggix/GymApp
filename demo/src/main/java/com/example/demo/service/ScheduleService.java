package com.example.demo.service;

import com.example.demo.model.Trainer;
import com.example.demo.model.Workout;
import com.example.demo.model.dto.ScheduleDto;

import java.time.LocalDateTime;
import java.util.List;

public interface ScheduleService {

    ScheduleDto find(int id);

    int create(LocalDateTime dateAndTime, int trainerId, int workoutId);

    List<ScheduleDto> findAll();

    void edit(int id, LocalDateTime dateAndTime, int trainerId, int workoutId);

    void deleteById(int id);
}
