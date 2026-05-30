package com.example.demo1.input;

public record UpdateUserAccountInputModel(
        String email,
        String password,
        String login,
        String name
) {
}
