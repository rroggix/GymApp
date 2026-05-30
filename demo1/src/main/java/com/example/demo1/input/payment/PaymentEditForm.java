package com.example.demo1.input.payment;

import java.time.LocalDate;

public record PaymentEditForm(
        int id,
        double amount,
        LocalDate date
) {
}
