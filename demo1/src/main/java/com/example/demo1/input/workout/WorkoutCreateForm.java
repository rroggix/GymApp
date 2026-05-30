package com.example.demo1.input.workout;

public record WorkoutCreateForm(
        String name,
        String workoutType,
        Double duration
) {
}
