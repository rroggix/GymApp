package com.example.demo1.viewModel.membership;

import com.example.demo1.viewModel.BaseViewModel;

import java.util.List;

public record MembershipListViewModel(
        BaseViewModel base,
        List<MembershipViewModel> membership,
        Integer totalPages
) {
}
