package com.example.demo1.viewModel.membership;

import com.example.demo1.viewModel.BaseViewModel;

public record MembershipDetailsViewModel(
        BaseViewModel base,
        MembershipViewModel membership
) {
}
