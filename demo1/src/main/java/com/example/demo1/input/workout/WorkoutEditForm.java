package com.example.demo1.input.workout;

public record WorkoutEditForm(
        int id,
        String name,
        String workoutType,
        Double duration
) {
}
