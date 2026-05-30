package com.example.demo1.input.user;

public record UserEditForm(
        int id,
        String name,
        String surname,
        String email
) {
}
