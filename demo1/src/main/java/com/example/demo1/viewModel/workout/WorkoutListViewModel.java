package com.example.demo1.viewModel.workout;

import com.example.demo1.viewModel.BaseViewModel;

import java.util.List;

public record WorkoutListViewModel(
        BaseViewModel base,
        List<WorkoutViewModel> workout,
        Integer totalPages
) {
}
