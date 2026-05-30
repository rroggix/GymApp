package com.example.demo1.input.schedule;

import java.time.LocalDateTime;

public record ScheduleEditForm(
        int id,
        LocalDateTime dateAndTime,
        String trainer,
        String workout
) {
}
