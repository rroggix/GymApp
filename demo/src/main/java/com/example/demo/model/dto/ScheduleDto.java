package com.example.demo.model.dto;

import org.antlr.v4.runtime.misc.NotNull;

import java.time.LocalDateTime;

public class ScheduleDto {

    private int id;
    private LocalDateTime dateAndTime;
    private int trainerId;
    private int workoutId;

    public ScheduleDto(int id, LocalDateTime dateAndTime, int trainerId, int workoutId) {
        this.id = id;
        this.dateAndTime = dateAndTime;
        this.trainerId = trainerId;
        this.workoutId = workoutId;
    }

    @NotNull
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    @NotNull
    public LocalDateTime getDateAndTime() {
        return dateAndTime;
    }

    public void setDateAndTime(LocalDateTime dateAndTime) {
        this.dateAndTime = dateAndTime;
    }

    @NotNull
    public int getTrainerId() {
        return trainerId;
    }

    public void setTrainerId(int trainerId) {
        this.trainerId = trainerId;
    }

    @NotNull
    public int getWorkoutId() {
        return workoutId;
    }

    public void setWorkoutId(int workoutId) {
        this.workoutId = workoutId;
    }
}
