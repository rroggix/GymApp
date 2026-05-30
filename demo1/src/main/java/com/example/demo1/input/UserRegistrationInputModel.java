package com.example.demo1.input;

public record UserRegistrationInputModel(
        String email,
        String password,
        String login,
        String name
) {
}
