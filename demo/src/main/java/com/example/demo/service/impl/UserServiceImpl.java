package com.example.demo.service.impl;

import com.example.demo.model.User;
import com.example.demo.model.dto.UserDto;
import com.example.demo.model.enums.TrainerSpecialization;
import com.example.demo.repository.UserRepository;
import com.example.demo.service.UserService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private final UserRepository userRepository;

    @Autowired
    private final ModelMapper modelMapper;

    public UserServiceImpl(UserRepository userRepository, ModelMapper modelMapper) {
        this.userRepository = userRepository;
        this.modelMapper = modelMapper;
    }

    @Override
    public UserDto find(int id) {
        Optional<User> user = userRepository.findById(id);
        return modelMapper.map(user, UserDto.class);
    }

    @Override
    public int create(String name, String surname, String email) {
        User user = new User(name, surname, email);
        User userCreated = userRepository.save(user);
        return userCreated.getId();
    }

    @Override
    public List<UserDto> findAll() {
        return userRepository.findAll().stream().map((user) -> modelMapper.map(user, UserDto.class)).toList();
    }

    @Override
    public void deleteById(int id) {
        userRepository.deleteById(id);
    }

    @Override
    public void edit(int id, String name, String surname, String email) {
        var user = userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found"));
        user.setId(id);
        user.setName(name);
        user.setSurname(surname);
        user.setEmail(email);
    }
}