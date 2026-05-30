package com.example.demo1.viewModel.workout;

import com.example.demo1.viewModel.BaseViewModel;

public record WorkoutDetailsViewModel(
        BaseViewModel base,
        WorkoutViewModel workout
) {
}
