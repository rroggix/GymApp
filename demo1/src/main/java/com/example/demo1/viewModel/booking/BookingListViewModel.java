package com.example.demo1.viewModel.booking;

import com.example.demo1.viewModel.BaseViewModel;

import java.util.List;

public record BookingListViewModel(
        BaseViewModel base,
        List<BookingViewModel> booking,
        Integer totalPages
) {
}
