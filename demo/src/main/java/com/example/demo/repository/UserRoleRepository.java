package com.example.demo.repository;

import com.example.demo.model.Role;
import com.example.demo.model.enums.UserRoles;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRoleRepository {
    Optional<Role> findRoleByName(UserRoles roles);

    long count();
}
