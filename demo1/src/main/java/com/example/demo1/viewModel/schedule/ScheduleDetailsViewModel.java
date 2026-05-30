package com.example.demo1.viewModel.schedule;

import com.example.demo1.viewModel.BaseViewModel;

public record ScheduleDetailsViewModel(
        BaseViewModel base,
        ScheduleViewModel schedule
) {
}
