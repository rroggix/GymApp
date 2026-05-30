package com.example.demo.service;

import com.example.demo.model.dto.UserDto;

import java.util.List;

public interface UserService {

    UserDto find(int id);

    int create(String name, String surname, String email);

    List<UserDto> findAll();

}
