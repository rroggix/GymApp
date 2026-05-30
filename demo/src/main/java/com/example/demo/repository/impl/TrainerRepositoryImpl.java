package com.example.demo.repository.impl;

import com.example.demo.model.Trainer;
import com.example.demo.repository.BaseRepository;
import com.example.demo.repository.TrainerRepository;
import org.springframework.stereotype.Repository;

@Repository
public class TrainerRepositoryImpl extends BaseRepository<Trainer> implements TrainerRepository {

    public TrainerRepositoryImpl(){
        super(Trainer.class);
    }
}
