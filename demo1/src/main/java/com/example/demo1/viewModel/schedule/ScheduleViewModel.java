package com.example.demo1.viewModel.schedule;

import java.time.LocalDateTime;

public record ScheduleViewModel(
        int id,
        LocalDateTime dateAndTime,
        String trainer,
        String workout
) {
}
