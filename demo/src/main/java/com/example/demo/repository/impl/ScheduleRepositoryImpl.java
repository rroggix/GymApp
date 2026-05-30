package com.example.demo.repository.impl;

import com.example.demo.model.Schedule;
import com.example.demo.repository.BaseRepository;
import com.example.demo.repository.ScheduleRepository;
import org.springframework.stereotype.Repository;

@Repository
public class ScheduleRepositoryImpl extends BaseRepository<Schedule> implements ScheduleRepository {

    public ScheduleRepositoryImpl(){
        super(Schedule.class);
    }
}
