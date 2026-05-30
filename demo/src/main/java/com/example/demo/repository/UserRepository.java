package com.example.demo.repository;

import com.example.demo.model.User;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository {

    Optional<User> findById(int userId);
    User save(User user);
    List<User> findAll();

    Optional<User> findByEmail(String email);

    Optional<User> findByLogin(String login);

    long count();

    void deleteById(int id);
}
