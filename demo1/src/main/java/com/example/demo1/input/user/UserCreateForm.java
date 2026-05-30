package com.example.demo1.input.user;

public record UserCreateForm(
        String name,
        String surname,
        String email
) {
}
