package com.example.demo1.viewModel.user;

import com.example.demo1.viewModel.BaseViewModel;

import java.util.List;

public record UserListViewModel(
        BaseViewModel base,
        List<UserViewModel> user,
        Integer totalPages
) {
}
