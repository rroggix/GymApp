package com.example.demo1.viewModel;

public record PersonalAccountViewModel(
        BaseViewModel baseViewModel,
        String login,
        String password,
        String name,
        String email
) {
}
