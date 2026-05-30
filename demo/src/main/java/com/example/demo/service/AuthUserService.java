package com.example.demo.service;

import com.example.demo.model.User;
import com.example.demo.model.dto.UserRegistrationDto;

public interface AuthUserService {

    void register(UserRegistrationDto registrationDto);

    User getUser(String login);
}
