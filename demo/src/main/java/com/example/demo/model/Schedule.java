package com.example.demo.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "schedule")
public class Schedule {

    private int id;
    private LocalDateTime dateAndTime;
    private Trainer trainer;
    private Workout workout;

    public Schedule(int id, LocalDateTime dateAndTime, Trainer trainer, Workout workout) {
        this.id = id;
        this.dateAndTime = dateAndTime;
        this.trainer = trainer;
        this.workout = workout;
    }

    public Schedule(LocalDateTime dateAndTime, Trainer trainer, Workout workout) {
        this.dateAndTime = dateAndTime;
        this.trainer = trainer;
        this.workout = workout;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = " id", nullable = false)
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    @Column(name = "dateAndTime")
    public LocalDateTime getDateAndTime() {
        return dateAndTime;
    }

    public void setDateAndTime(LocalDateTime dateAndTime) {
        this.dateAndTime = dateAndTime;
    }

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "trainer", nullable = false)
    public Trainer getTrainer() {
        return trainer;
    }

    public void setTrainer(Trainer trainer) {
        this.trainer = trainer;
    }

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "workout", nullable = false)
    public Workout getWorkout() {
        return workout;
    }

    public void setWorkout(Workout workout) {
        this.workout = workout;
    }
}
