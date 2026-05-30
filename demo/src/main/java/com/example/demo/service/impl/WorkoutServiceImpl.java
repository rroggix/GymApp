package com.example.demo.service.impl;

import com.example.demo.model.Workout;
import com.example.demo.model.enums.WorkoutType;
import com.example.demo.model.dto.WorkoutDto;
import com.example.demo.repository.WorkoutRepository;
import com.example.demo.service.WorkoutService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class WorkoutServiceImpl implements WorkoutService {

    @Autowired
    private final WorkoutRepository workoutRepository;

    @Autowired
    private final ModelMapper modelMapper;

    public WorkoutServiceImpl(WorkoutRepository workoutRepository, ModelMapper modelMapper) {
        this.workoutRepository = workoutRepository;
        this.modelMapper = modelMapper;
    }

    @Override
    public WorkoutDto find(int id) {
        Optional<Workout> workout = workoutRepository.findById(id);
        return modelMapper.map(workout, WorkoutDto.class);
    }

    @Override
    public int create(String name, WorkoutType workoutType, Double duration) {
        Workout workout = new Workout(name, workoutType, duration);
        return workoutRepository.save(workout).getId();
    }

    @Override
    public List<WorkoutDto> findAll() {
        return workoutRepository.findAll().stream().map((workout) -> modelMapper.map(workout, WorkoutDto.class)).toList();
    }

    @Override
    public void edit(int id, String name, WorkoutType workoutType, double duration) {
        var workout = workoutRepository.findById(id).orElseThrow(() -> new RuntimeException("Workout not found"));
        workout.setId(id);
        workout.setName(name);
        workout.setWorkoutType(workoutType);
        workout.setDuration(duration);
    }
}
