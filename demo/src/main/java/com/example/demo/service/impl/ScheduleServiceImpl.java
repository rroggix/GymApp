package com.example.demo.service.impl;

import com.example.demo.model.Schedule;
import com.example.demo.model.Trainer;
import com.example.demo.model.Workout;
import com.example.demo.model.dto.ScheduleDto;
import com.example.demo.repository.ScheduleRepository;
import com.example.demo.service.ScheduleService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class ScheduleServiceImpl implements ScheduleService {

    @Autowired
    private final ScheduleRepository scheduleRepository;

    @Autowired
    private final ModelMapper modelMapper;

    public ScheduleServiceImpl(ScheduleRepository scheduleRepository, ModelMapper modelMapper) {
        this.scheduleRepository = scheduleRepository;
        this.modelMapper = modelMapper;
    }


    @Override
    public ScheduleDto find(int id) {
        Optional<Schedule> schedule = scheduleRepository.findById(id);
        return modelMapper.map(schedule, ScheduleDto.class);
    }

    @Override
    public int create(LocalDateTime dateAndTime, int trainerId, int workoutId) {
        Trainer trainer = new Trainer();
        trainer.setId(trainerId);
        Workout workout = new Workout();
        workout.setId(workoutId);
        Schedule schedule = new Schedule(dateAndTime, trainer, workout);
        Schedule createdSchedule = scheduleRepository.save(schedule);
        return createdSchedule.getId();
    }

    @Override
    public List<ScheduleDto> findAll(){
      return scheduleRepository.findAll().stream().map((schedule) -> modelMapper.map(schedule, ScheduleDto.class)).toList();
    }

    @Override
    public void edit(int id, LocalDateTime dateAndTime, int trainerId, int workoutId) {
        Trainer trainer = new Trainer();
        trainer.setId(trainerId);

        Workout workout = new Workout();
        workout.setId(workoutId);

        var schedule = scheduleRepository.findById(id).orElseThrow(() -> new RuntimeException("Schedule not found"));
        schedule.setId(id);
        schedule.setDateAndTime(dateAndTime);
        schedule.setTrainer(trainer);
        schedule.setWorkout(workout);
    }

    @Override
    public void deleteById(int id) {
        scheduleRepository.deleteById(id);
    }
}
