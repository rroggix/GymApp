package com.example.demo1.viewModel.schedule;

import com.example.demo1.viewModel.BaseViewModel;
import com.example.demo1.viewModel.trainer.TrainerViewModel;

import java.util.List;

public record ScheduleListViewModel(
        BaseViewModel base,
        List<ScheduleViewModel> schedule,
        Integer totalPages
) {
}
