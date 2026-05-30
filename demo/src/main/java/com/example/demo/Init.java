package com.example.demo;

import com.example.demo.model.Role;
import com.example.demo.model.User;
import com.example.demo.model.enums.UserRoles;
import com.example.demo.repository.impl.UserRepositoryImpl;
import com.example.demo.repository.impl.UserRoleRepositoryImpl;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class Init implements CommandLineRunner {

    private final UserRepositoryImpl userSecurityRepository;

    private final UserRoleRepositoryImpl userRoleRepository;
    private final PasswordEncoder passwordEncoder;
    private final String defaultPassword;

    public Init(UserRepositoryImpl userSecurityRepository, UserRoleRepositoryImpl userRoleRepository, PasswordEncoder passwordEncoder, @Value("${app.default.password}") String defaultPassword) {
        this.userSecurityRepository = userSecurityRepository;
        this.userRoleRepository = userRoleRepository;
        this.passwordEncoder = passwordEncoder;
        this.defaultPassword = defaultPassword;
    }

    @Override
    public void run(String... args) throws Exception {
        initRoles();
        initUsers();
    }

    private void initRoles() {
        if (userRoleRepository.count() == 0) {
            var moderatorRole = new Role(UserRoles.MODERATOR);
            var adminRole = new Role(UserRoles.ADMIN);
            var normalUserRole = new Role(UserRoles.USER);
            userRoleRepository.save(moderatorRole);
            userRoleRepository.save(adminRole);
            userRoleRepository.save(normalUserRole);
        }
    }

    private void initUsers() {
        if (userSecurityRepository.count() == 0) {
            initAdmin();
            initModerator();
            initNormalUser();
        }
    }

    private void initAdmin() {
        var adminRole = userRoleRepository.findRoleByName(UserRoles.ADMIN).orElseThrow();
        userSecurityRepository.save(createUser("admin", "admin@example.com", adminRole));
    }

    private void initModerator() {
        var moderatorRole = userRoleRepository.findRoleByName(UserRoles.MODERATOR).orElseThrow();
        userSecurityRepository.save(createUser("moderator", "moderator@example.com", moderatorRole));
    }

    private void initNormalUser() {
        var userRole = userRoleRepository.findRoleByName(UserRoles.USER).orElseThrow();
        userSecurityRepository.save(createUser("user", "user@example.com", userRole));
    }

    private User createUser(String login, String email, Role role) {
        var user = new User();
        user.setLogin(login);
        user.setName(login);
        user.setSurname("");
        user.setEmail(email);
        user.setPassword(passwordEncoder.encode(defaultPassword));
        user.setRoles(List.of(role));
        return user;
    }
}
