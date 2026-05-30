package com.example.demo.model.dto;

import com.example.demo.model.enums.WorkoutType;
import org.antlr.v4.runtime.misc.NotNull;

public class WorkoutDto {

    private int id;
    private String name;
    private WorkoutType workoutType;
    private Double duration;

    public WorkoutDto(int id, String name, WorkoutType workoutType, Double duration) {
        this.id = id;
        this.name = name;
        this.workoutType = workoutType;
        this.duration = duration;
    }

    @NotNull
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    @NotNull
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @NotNull
    public WorkoutType getWorkoutType() {
        return workoutType;
    }

    public void setWorkoutType(WorkoutType workoutType) {
        this.workoutType = workoutType;
    }

    @NotNull
    public Double getDuration() {
        return duration;
    }

    public void setDuration(Double duration) {
        this.duration = duration;
    }
}
