package com.example.demo1.viewModel.user;

import com.example.demo1.viewModel.BaseViewModel;

public record UserDetailsViewModel(
        BaseViewModel base,
        UserViewModel user
) {
}
