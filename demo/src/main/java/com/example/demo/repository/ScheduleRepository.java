package com.example.demo.repository;

import com.example.demo.model.Schedule;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ScheduleRepository {

    Optional<Schedule> findById(int id);
    Schedule save(Schedule schedule);
    List<Schedule> findAll();

    void deleteById(int id);
}
