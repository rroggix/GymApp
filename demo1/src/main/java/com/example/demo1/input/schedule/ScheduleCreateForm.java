package com.example.demo1.input.schedule;

import java.time.LocalDateTime;

public record ScheduleCreateForm(
        LocalDateTime dateAndTime,
        String trainer,
        String workout
) {
}
