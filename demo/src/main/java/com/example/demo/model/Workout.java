package com.example.demo.model;

import com.example.demo.model.enums.WorkoutType;
import jakarta.persistence.*;

@Entity
@Table(name = "Workout")
public class Workout {

    private int id;
    private String name;
    private WorkoutType workoutType;
    private Double duration;

    public Workout(int id, String name, WorkoutType workoutType, Double duration) {
        this.id = id;
        this.name = name;
        this.workoutType = workoutType;
        this.duration = duration;
    }

    public Workout(String name, WorkoutType workoutType, Double duration) {
        this.name = name;
        this.workoutType = workoutType;
        this.duration = duration;
    }

    public Workout() {
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    @Column(name = "name", nullable = false)
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Enumerated(EnumType.STRING)
    @Column(name = "workoutType", unique = true)
    public WorkoutType getWorkoutType() {
        return workoutType;
    }

    public void setWorkoutType(WorkoutType workoutType) {
        this.workoutType = workoutType;
    }

    @Column(name = "duration", nullable = false)
    public Double getDuration() {
        return duration;
    }

    public void setDuration(Double duration) {
        this.duration = duration;
    }
}
