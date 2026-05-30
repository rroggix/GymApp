package com.example.demo.repository.impl;

import com.example.demo.model.Workout;
import com.example.demo.repository.BaseRepository;
import com.example.demo.repository.WorkoutRepository;
import org.springframework.stereotype.Repository;

@Repository
public class WorkoutRepositoryImpl extends BaseRepository<Workout> implements WorkoutRepository{

    public WorkoutRepositoryImpl(){
        super(Workout.class);
    }
}
