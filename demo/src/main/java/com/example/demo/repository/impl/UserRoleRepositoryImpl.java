package com.example.demo.repository.impl;

import com.example.demo.model.Role;
import com.example.demo.model.enums.UserRoles;
import com.example.demo.repository.BaseRepository;
import com.example.demo.repository.UserRoleRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class UserRoleRepositoryImpl extends BaseRepository<Role> implements UserRoleRepository {

    public UserRoleRepositoryImpl() {
        super(Role.class);
    }

    @Override
    @Transactional
    public Optional<Role> findRoleByName(UserRoles roles) {
        String jpql = "SELECT r FROM Role r WHERE r.name = :name";
        return getEntityManger().createQuery(jpql, Role.class)
                .setParameter("name", roles)
                .getResultStream()
                .findFirst();
    }

    @Override
    @Transactional
    public long count() {
        String jpql = "SELECT COUNT(r) FROM Role r";
        return getEntityManger().createQuery(jpql, Long.class).getSingleResult();
    }
}
