package com.example.demo.repository;

import com.example.demo.model.Trainer;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TrainerRepository {

    Optional<Trainer> findById(int id);
    Trainer save(Trainer trainer);
    List<Trainer> findAll();

    void deleteById(int id);
}
