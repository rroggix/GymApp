package com.example.demo1.input.payment;

import jakarta.validation.constraints.Min;

public record PaymentSearchForm(
        String searchTerm,
        @Min(value = 0, message = "page > 0")
        Integer page,
        @Min(value = 1, message = "size > 1")
        Integer size
) {
}
