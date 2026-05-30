package com.example.demo.service;

import com.example.demo.model.dto.UserDto;
import com.example.demo.model.enums.TrainerSpecialization;

import java.util.List;

public interface UserService {

    UserDto find(int id);

    int create(String name, String surname, String email);

    List<UserDto> findAll();

    void deleteById(int id);

    void edit(int id, String name, String surname, String email);

}
