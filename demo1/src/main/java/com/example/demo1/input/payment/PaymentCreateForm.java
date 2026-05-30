package com.example.demo1.input.payment;

import java.time.LocalDate;

public record PaymentCreateForm(
        double amount,
        LocalDate date
) {
}
