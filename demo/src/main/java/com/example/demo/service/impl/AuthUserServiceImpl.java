package com.example.demo.service.impl;

import com.example.demo.model.User;
import com.example.demo.model.dto.UserRegistrationDto;
import com.example.demo.model.enums.UserRoles;
import com.example.demo.repository.UserRoleRepository;
import com.example.demo.repository.impl.UserRepositoryImpl;
import com.example.demo.service.AuthUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AuthUserServiceImpl implements AuthUserService {

    @Autowired
    private final UserRepositoryImpl userSecurityRepository;

    @Autowired
    private final UserRoleRepository userRoleRepository;

    private PasswordEncoder passwordEncoder;

    public AuthUserServiceImpl(UserRepositoryImpl userSecurityRepository, UserRoleRepository userRoleRepository, PasswordEncoder passwordEncoder) {
        this.userSecurityRepository = userSecurityRepository;
        this.userRoleRepository = userRoleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void register(UserRegistrationDto registrationDto) {
        if (!registrationDto.getPassword().equals(registrationDto.getConfirmPassword())) {
            throw new RuntimeException("passwords.match");
        }

        if (userSecurityRepository.findByLogin(registrationDto.getLogin()).isPresent()) {
            throw new RuntimeException("login.used");
        }

        Optional<User> byEmail = this.userSecurityRepository.findByEmail(registrationDto.getEmail());

        if (byEmail.isPresent()) {
            throw new RuntimeException("email.used");
        }

        var userRole = userRoleRepository.findRoleByName(UserRoles.USER).orElseThrow();

        User user = new User();
        user.setLogin(registrationDto.getLogin());
        user.setName(registrationDto.getName());
        user.setSurname("");
        user.setEmail(registrationDto.getEmail());
        user.setPassword(passwordEncoder.encode(registrationDto.getPassword()));
        user.setRoles(List.of(userRole));

        this.userSecurityRepository.save(user);
    }

    public User getUser(String login) {
        return userSecurityRepository.findByLogin(login)
                .orElseThrow(() -> new UsernameNotFoundException(login + " was not found!"));
    }
}
