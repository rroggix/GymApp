package com.example.demo1.viewModel.trainer;

import com.example.demo1.viewModel.BaseViewModel;

public record TrainerDetailsViewModel(
        BaseViewModel base,
        TrainerViewModel trainer
) {
}
