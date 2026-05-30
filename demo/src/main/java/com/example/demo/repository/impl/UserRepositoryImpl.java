package com.example.demo.repository.impl;

import com.example.demo.model.User;
import com.example.demo.repository.BaseRepository;
import com.example.demo.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class UserRepositoryImpl extends BaseRepository<User> implements UserRepository {

    public UserRepositoryImpl() {
        super(User.class);
    }

    @Override
    @Transactional
    public Optional<User> findByEmail(String email) {
        String jpql = "SELECT u FROM User u WHERE LOWER(u.email) = LOWER(:email)";
        return getEntityManger().createQuery(jpql, User.class)
                .setParameter("email", email)
                .getResultStream()
                .findFirst();
    }

    @Override
    @Transactional
    public Optional<User> findByLogin(String login) {
        String jpql = "SELECT u FROM User u WHERE LOWER(u.login) = LOWER(:login)";
        return getEntityManger().createQuery(jpql, User.class)
                .setParameter("login", login)
                .getResultStream()
                .findFirst();
    }

    @Override
    @Transactional
    public long count() {
        String jpql = "SELECT COUNT(u) FROM User u";
        return getEntityManger().createQuery(jpql, Long.class).getSingleResult();
    }
}
