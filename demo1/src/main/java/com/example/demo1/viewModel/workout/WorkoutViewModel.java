package com.example.demo1.viewModel.workout;

public record WorkoutViewModel(
        int id,
        String name,
        String workoutType,
        Double duration
) {
}
