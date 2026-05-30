package com.example.demo1.input.schedule;

import jakarta.validation.constraints.Min;

public record ScheduleSearchForm(
        String searchTerm,
        @Min(value = 0, message = "page > 0")
        Integer page,
        @Min(value = 1, message = "size > 1")
        Integer size
) {
}
