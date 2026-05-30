package com.example.demo1.viewModel.trainer;

import com.example.demo1.viewModel.BaseViewModel;

import java.util.List;

public record TrainerListViewModel(
        BaseViewModel base,
        List<TrainerViewModel> trainer,
        Integer totalPages
) {
}
