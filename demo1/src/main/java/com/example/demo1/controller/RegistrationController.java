package com.example.demo1.controller;

import com.example.demo1.input.UserRegistrationInputModel;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping("/registration")
public interface RegistrationController {

    @GetMapping()
    String registration();

    @PostMapping()
    String userRegistration(UserRegistrationInputModel userRegistrationInputModel);
}
