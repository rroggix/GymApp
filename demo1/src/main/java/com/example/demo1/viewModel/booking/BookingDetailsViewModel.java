package com.example.demo1.viewModel.booking;

import com.example.demo1.viewModel.BaseViewModel;

public record BookingDetailsViewModel(
        BaseViewModel base,
        BookingViewModel booking
) {
}
