package com.example.demo1.viewModel.payment;

import com.example.demo1.viewModel.BaseViewModel;

import java.util.List;

public record PaymentListViewModel(
        BaseViewModel base,
        List<PaymentViewModel> payment,
        Integer totalPages
) {
}
