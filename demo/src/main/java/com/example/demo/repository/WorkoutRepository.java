package com.example.demo.repository;

import com.example.demo.model.Workout;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface WorkoutRepository {

    Optional<Workout> findById(int id);
    Workout save(Workout workout);
    List<Workout> findAll();
}
