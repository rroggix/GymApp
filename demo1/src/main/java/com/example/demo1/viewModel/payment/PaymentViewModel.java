package com.example.demo1.viewModel.payment;

import java.time.LocalDate;

public record PaymentViewModel(
        int id,
        double amount,
        LocalDate date
) {
}
