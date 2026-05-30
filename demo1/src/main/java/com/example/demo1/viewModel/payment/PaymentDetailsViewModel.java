package com.example.demo1.viewModel.payment;

import com.example.demo1.viewModel.BaseViewModel;

public record PaymentDetailsViewModel(
        BaseViewModel base,
        PaymentViewModel payment
) {
}
